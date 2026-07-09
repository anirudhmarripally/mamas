package com.MAMA.Util2;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.MAMA.Models.VendorEnquiry;
import com.MAMA.Models.VendorEnquiry.RoleEnum;
import com.MAMA.Repo.VendorEnquiryRepo;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//@Component
//public class SubscriptionFilter extends OncePerRequestFilter {
//
//    @Autowired
//    private VendorEnquiryRepo vendorEnquiryRepo;
//
//    @Autowired
//    private JwtTokenProvider jwtTokenProvider;
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request,
//                                    HttpServletResponse response,
//                                    FilterChain filterChain)
//            throws ServletException, IOException {
//        String token = jwtTokenProvider.resolveToken(request);
//
//        if (token != null && jwtTokenProvider.validateToken(token)) {
//            String username = jwtTokenProvider.getUsername(token);
//            VendorEnquiry vendorEnquiry = vendorEnquiryRepo.findByUsername(username)
//                    .orElseThrow(() -> new RuntimeException("User not found"));
//
//            if (vendorEnquiry.getVendorSubscription() == null || vendorEnquiry.getVendorSubscription().isExpired()) {
//                response.sendError(HttpServletResponse.SC_FORBIDDEN, "Subscription expired. Please renew your plan.");
//                return;
//            }
//        }
//        filterChain.doFilter(request, response);
//    }
//
//}


@Component
public class SubscriptionFilter extends OncePerRequestFilter {

    @Autowired
    private VendorEnquiryRepo vendorEnquiryRepo;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {
        // 1. Resolve and validate token
        String token = jwtTokenProvider.resolveToken(request);
        if (token != null && jwtTokenProvider.validateToken(token)) {
            String username = jwtTokenProvider.getUsername(token);

            // 2. Load the user (could be vendor or employee)
            VendorEnquiry self = vendorEnquiryRepo.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("User not found: " + username));

            // 3. If employee, switch to parent vendor
            VendorEnquiry toCheck = self.getRole() == RoleEnum.EMPLOYEE && self.getParentId() != null
                    ? vendorEnquiryRepo.findById(self.getParentId())
                        .orElseThrow(() -> new RuntimeException("Parent vendor not found for employee"))
                    : self;

            // 4. Block if no subscription or expired
            if (toCheck.getVendorSubscription() == null || toCheck.getVendorSubscription().isExpired()) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN,
                        "Subscription expired for " +
                        (self.getRole() == RoleEnum.EMPLOYEE ? "parent vendor" : "vendor") +
                        ". Please renew your plan.");
                return;
            }
        }

        // 5. Continue filter chain if OK
        filterChain.doFilter(request, response);
    }
}

