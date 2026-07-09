package com.MAMA.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.MAMA.Models.CashBilling;

@Repository
public interface CashBillingRepo extends JpaRepository<CashBilling, Long>{

//	CashBilling findByOrderOrderId(Long orderId);

	CashBilling findByOrderId(Long orderId);

	
}
