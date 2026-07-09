package com.MAMA.Util2;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.VendorEnquiry;
import com.MAMA.Models.VendorEnquiry.RoleEnum;
import com.MAMA.Repo.VendorEnquiryRepo;
import com.Util.EmailService;
import com.Util.ResourceNotFoundException;



@RestController
@RequestMapping("/api/auth")
public class AuthController {

	@Autowired
	private EmailService emailService;
	
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;
    
    @Autowired
    private VendorEnquiryRepo vendorEnquiryRepo;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> authenticateUser(
            @RequestParam String username,
            @RequestParam String password) {

        // 1) Authenticate credentials
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(username, password)
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // 2) Generate JWT
        String token = jwtTokenProvider.generateToken(authentication);

        // 3) Unwrap VendorEnquiry from CustomUserDetails
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        VendorEnquiry vendor = userDetails.getVendorEnquiry();

        // 4) Build response
        AuthResponse resp = new AuthResponse(
            token,
            vendor.getVendorId(),
            vendor.getRole()      // RoleEnum.VENDOR or RoleEnum.EMPLOYEE
        );

        return ResponseEntity.ok(resp);
    }
    @PutMapping("/reset-password")
    public ResponseEntity<?> resetPasswordWithoutToken(@RequestParam String username) {
        VendorEnquiry user = vendorEnquiryRepo.findByUsername(username).orElseThrow(() -> new ResourceNotFoundException("username not found"));
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Vendor not found.");
        }
        String name = user.getName().replaceAll("\\s+", "");
        String prefix = name.length() >= 3 ? name.substring(0, 3) : name;
        Random random = new Random();
        int rand1 = random.nextInt(10) + 1;
        int rand2 = random.nextInt(10) + 1;
        int rand3 = random.nextInt(10) + 1;

        String generatedPassword = prefix +"@" + rand1 + rand2 + rand3;

        user.setPassword(passwordEncoder.encode(generatedPassword));
        vendorEnquiryRepo.save(user);
        emailService.sendVendorEnquiryEmail(user,generatedPassword);

        return ResponseEntity.ok("Password has been reset successfully and send to the mail.");
    }

    

}
