package com.MAMA.Util2;

import java.io.IOException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.MAMA.Models.VendorEnquiry;
import com.MAMA.Repo.VendorEnquiryRepo;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Autowired
    private VendorEnquiryRepo vendorEnquiryRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain)
            throws ServletException, IOException {

        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            try {
                String username = jwtTokenProvider.extractUsername(token);

                if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

                    CustomUserDetails userDetails =
                            (CustomUserDetails) userDetailsService.loadUserByUsername(username);

                    if (jwtTokenProvider.validateToken(token, userDetails)) {
                        String role = userDetails.getAuthorities().iterator().next().getAuthority();
                        System.out.printf("SECURITY FILTER: user=%s, role=%s, parentId=%s%n",
                        	    userDetails.getUsername(),
                        	    role,
                        	    userDetails.getParentId());
                        

                        if ("ROLE_VENDOR".equals(role)) {
                            if (!userDetails.isSubscriptionActive()) {
                                response.sendError(HttpServletResponse.SC_FORBIDDEN,
                                        "Subscription required for vendor access");
                                return;
                            }

                        } else if ("ROLE_EMPLOYEE".equals(role)) {
                            Long parentId = userDetails.getParentId();
                            if (parentId == null) {
                                response.sendError(HttpServletResponse.SC_FORBIDDEN,
                                        "Missing parent vendor for employee");
                                return;
                            }

                            Optional<VendorEnquiry> maybeParent = vendorEnquiryRepository.findById(parentId);
                            System.out.println("→ parent found? " + maybeParent.isPresent());
                            maybeParent.ifPresent(p -> {
                                boolean expired = p.getVendorSubscription() == null || p.getVendorSubscription().isExpired();
                                System.out.println("→ parent subscription expired? " + expired);
                            });

//                            if (parent.getVendorSubscription() == null
//                                    || parent.getVendorSubscription().isExpired()) {
//                                response.sendError(HttpServletResponse.SC_FORBIDDEN,
//                                        "Subscription required for vendor's employee");
//                                return;
//                            }
                            if (!maybeParent.isPresent()) {
                                response.sendError(HttpServletResponse.SC_FORBIDDEN,
                                        "Parent vendor not found");
                                return;
                            }

                            VendorEnquiry parent = maybeParent.get();
                            if (parent.getVendorSubscription() == null || parent.getVendorSubscription().isExpired()) {
                                response.sendError(HttpServletResponse.SC_FORBIDDEN,
                                        "Parent vendor subscription expired");
                                return;
                            }
                        }

                        // Set the authentication context
                        UsernamePasswordAuthenticationToken auth =
                                new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                        auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                        SecurityContextHolder.getContext().setAuthentication(auth);
                    }
                }

            } catch (Exception ex) {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid or expired token");
                return;
            }
        }

        chain.doFilter(request, response);
    }



      
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI();
        return path.startsWith("/api/auth/login") || 
                path.startsWith("/swagger-ui") || 
                path.startsWith("/v3/api-docs"); // 
    }
}
