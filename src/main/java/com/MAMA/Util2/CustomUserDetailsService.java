package com.MAMA.Util2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.MAMA.Models.VendorEnquiry;
import com.MAMA.Repo.VendorEnquiryRepo;


@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private VendorEnquiryRepo vendorEnquiryRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        VendorEnquiry vendorEnquiry = vendorEnquiryRepo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));

        return new CustomUserDetails(vendorEnquiry);
    }
}