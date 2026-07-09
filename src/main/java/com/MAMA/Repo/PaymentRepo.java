package com.MAMA.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.MAMA.Models.Payment;

@Repository
public interface PaymentRepo extends JpaRepository<Payment, Long>{

	List<Payment> findByVendorEnquiry_VendorId(Long vendorId);


}
