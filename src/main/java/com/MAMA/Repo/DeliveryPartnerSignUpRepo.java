package com.MAMA.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.MAMA.Models.DeliveryPartnerSignUp;

public interface DeliveryPartnerSignUpRepo extends JpaRepository<DeliveryPartnerSignUp, Long> {

	DeliveryPartnerSignUp findByEmailId(String emailId);

	DeliveryPartnerSignUp findByMobileNumber(String mobileNumber);

	DeliveryPartnerSignUp findByPartnerUserId(String partnerUserId);
}
