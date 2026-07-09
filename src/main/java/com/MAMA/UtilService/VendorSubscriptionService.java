package com.MAMA.UtilService;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Helper.EnumCollections.PaymentStatus;
import com.MAMA.Models.Payment;
import com.MAMA.Models.SubscriptionPlan;
import com.MAMA.Models.VendorEnquiry;
import com.MAMA.Models.VendorSubscription;
import com.MAMA.Repo.PaymentRepo;
import com.MAMA.Repo.SubscriptionPlanRepo;
import com.MAMA.Repo.VendorEnquiryRepo;
import com.MAMA.Repo.VendorSubscriptionRepo;

@Service
public class VendorSubscriptionService {

    @Autowired
    private VendorSubscriptionRepo vendorSubscriptionRepo;

    @Autowired
    private VendorEnquiryRepo vendorEnquiryRepo;

    @Autowired
    private SubscriptionPlanRepo subscriptionPlanRepository;

    @Autowired
    private PaymentRepo paymentRepository;

  
    public VendorSubscription createUserSubscription(Long vendorId, Long planId, Long paymentId) {
        VendorEnquiry vendorEnquiry = vendorEnquiryRepo.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        SubscriptionPlan subscriptionPlan = subscriptionPlanRepository.findById(planId)
                .orElseThrow(() -> new RuntimeException("Subscription Plan not found"));

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        if (payment.getStatus() != PaymentStatus.PAID) {
            throw new RuntimeException("Subscription cannot be created without a successful payment");
        }

        VendorSubscription subscription = new VendorSubscription();
        subscription.setVendorEnquiry(vendorEnquiry);
        subscription.setSubscriptionPlan(subscriptionPlan);
        subscription.setPayment(payment);

       
        LocalDateTime startDate = LocalDateTime.now();
        LocalDateTime endDate = startDate.plusDays(subscriptionPlan.getDays());
        subscription.setStartDate(startDate);
        subscription.setEndDate(endDate);

        return vendorSubscriptionRepo.save(subscription);
    }

 
    public VendorSubscription getUserSubscriptionById(Long id) {
        return vendorSubscriptionRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User Subscription not found"));
    }

 
    public VendorSubscription updateUserSubscription(Long id, VendorSubscription subscriptionDetails) {
        return vendorSubscriptionRepo.findById(id).map(subscription -> {
            subscription.setVendorEnquiry(subscriptionDetails.getVendorEnquiry());
            subscription.setSubscriptionPlan(subscriptionDetails.getSubscriptionPlan());
            subscription.setPayment(subscriptionDetails.getPayment());

            // If payment is successful and subscription has not started, update dates
            if (subscription.getStartDate() == null &&
                    subscription.getPayment() != null &&
                    subscription.getPayment().getStatus() == PaymentStatus.PAID) {
                LocalDateTime startDate = LocalDateTime.now();
                subscription.setStartDate(startDate);
                subscription.setEndDate(startDate.plusDays(subscription.getSubscriptionPlan().getDays()));
            }

            return vendorSubscriptionRepo.save(subscription);
        }).orElseThrow(() -> new RuntimeException("Subscription not found with id " + id));
    }

 
    public void deleteUserSubscription(Long id) {
        if (!vendorSubscriptionRepo.existsById(id)) {
            throw new RuntimeException("User Subscription not found");
        }
        vendorSubscriptionRepo.deleteById(id);
    }

      public boolean isSubscriptionActive(Long vendorId) {
        return vendorSubscriptionRepo.findTopByVendorEnquiry_VendorIdOrderByEndDateDesc(vendorId)
               .map(subscription -> subscription.getEndDate().isAfter(LocalDateTime.now()))
                .orElse(false);  // Return false if no subscription exists
    }
}

