package com.MAMA.UtilService;

import java.time.LocalDateTime;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Helper.EnumCollections.PaymentStatus;
import com.MAMA.Models.Payment;
import com.MAMA.Models.PaymentRequest;
import com.MAMA.Models.SubscriptionPlan;
import com.MAMA.Models.VendorEnquiry;
import com.MAMA.Repo.PaymentRepo;
import com.MAMA.Repo.SubscriptionPlanRepo;
import com.MAMA.Repo.VendorEnquiryRepo;


@Service
public class PaymentService {

    @Autowired
    private PaymentRepo paymentRepository;
    
    @Autowired
    private VendorEnquiryRepo vendorEnquiryRepo;
    
    @Autowired
    private SubscriptionPlanRepo subscriptionPlanRepository;

    // Retrieve all payments
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // Retrieve payment by id
    public Optional<Payment> getPaymentById(Long id) {
        return paymentRepository.findById(id);
    }

    public Payment createPayment(PaymentRequest request) {
        VendorEnquiry vendorEnquiry = vendorEnquiryRepo.findById(request.getVendorId())
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        SubscriptionPlan plan = subscriptionPlanRepository.findById(request.getSubscriptionPlanId())
                .orElseThrow(() -> new RuntimeException("Subscription Plan not found"));

        Payment payment = new Payment();
        payment.setVendorEnquiry(vendorEnquiry);
        payment.setSubscriptionPlan(plan);
        payment.setAmount(request.getAmount());
        payment.setPaymentDate(LocalDateTime.now());
        payment.setStatus(PaymentStatus.PAID); // Set based on business logic
        payment.setTransactionId(request.getTransactionId());

        return paymentRepository.save(payment);
    }

    // Update an existing payment
    public Payment updatePayment(Long id, Payment paymentDetails) {
        return paymentRepository.findById(id).map(payment -> {
            payment.setVendorEnquiry(paymentDetails.getVendorEnquiry());
            payment.setSubscriptionPlan(paymentDetails.getSubscriptionPlan());
            payment.setAmount(paymentDetails.getAmount());
            payment.setPaymentDate(paymentDetails.getPaymentDate());
            payment.setStatus(paymentDetails.getStatus());
            payment.setTransactionId(paymentDetails.getTransactionId());
            return paymentRepository.save(payment);
        }).orElseThrow(() -> new RuntimeException("Payment not found with id " + id));
    }

    // Delete a payment by id
    public void deletePayment(Long id) {
        paymentRepository.deleteById(id);
    }
    
  
}
