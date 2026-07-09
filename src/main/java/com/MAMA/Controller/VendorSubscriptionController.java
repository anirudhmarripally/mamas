package com.MAMA.Controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.SubscriptionPlan;
import com.MAMA.Models.SubscriptionRequest;
import com.MAMA.Models.VendorEnquiry;
import com.MAMA.Models.VendorSubscription;
import com.MAMA.Repo.SubscriptionPlanRepo;
import com.MAMA.Repo.VendorEnquiryRepo;
import com.MAMA.Repo.VendorSubscriptionRepo;
import com.MAMA.UtilService.VendorSubscriptionService;



@RestController
@RequestMapping("/subscriptions")
public class VendorSubscriptionController {

    @Autowired
    private VendorSubscriptionService vendorSubscriptionService;
    
    @Autowired
    private VendorEnquiryRepo vendorEnquiryRepo;
    
    @Autowired
    private SubscriptionPlanRepo subscriptionPlanRepository;

    @Autowired
    private VendorSubscriptionRepo vendorSubscriptionRepo;

    // Create a new subscription
    @PostMapping("/subscribe")
    public ResponseEntity<VendorSubscription> createSubscription(@RequestBody SubscriptionRequest request) {
        VendorSubscription subscription = vendorSubscriptionService.createUserSubscription(
                request.getVendorId(), request.getSubscriptionPlanId(), request.getPaymentId()
        );
        return ResponseEntity.ok(subscription);
    }

    // Get user subscription by user ID
    @GetMapping("/user/{vendorId}")
    public ResponseEntity<VendorSubscription> getUserSubscription(@PathVariable Long vendorId) {
    	VendorSubscription subscription = vendorSubscriptionService.getUserSubscriptionById(vendorId);
        return ResponseEntity.ok(subscription);
    }

    // Check if a user's subscription is expired
    @GetMapping("/vendor/{vendorId}/expired")
    public ResponseEntity<Boolean> isSubscriptionExpired(@PathVariable Long vendorId) {
        boolean isExpired = vendorSubscriptionService.isSubscriptionActive(vendorId);
        return ResponseEntity.ok(isExpired);
    }
    
    @PostMapping("/renew")
    public ResponseEntity<?> renewSubscription(@RequestParam Long vendorId, @RequestParam Long planId) {
        VendorEnquiry vendorEnquiry = vendorEnquiryRepo.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("vendor not found"));

        SubscriptionPlan plan = subscriptionPlanRepository.findById(planId)
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        VendorSubscription subscription = vendorEnquiry.getVendorSubscription();
        if (subscription == null) {
            subscription = new VendorSubscription();
            subscription.setVendorEnquiry(vendorEnquiry);
        }

        subscription.setStartDate(LocalDateTime.now());
        subscription.setEndDate(LocalDateTime.now().plusDays(plan.getDays()));

        vendorSubscriptionRepo.save(subscription);
        return ResponseEntity.ok("Subscription renewed successfully.");
    }
}
