package com.MAMA.Service;

import java.util.List;

import com.MAMA.Models.CashBilling;
import com.MAMA.Paylods.CashBillingStatusDto;

public interface CashBillingService {

	CashBilling addBilling(Long orderId, CashBilling cashBilling);

	CashBilling getByOrderId(Long orderId);

	CashBilling getById(Long id);

	List<CashBilling> getAll();

	CashBilling editStatus(Long id, CashBillingStatusDto statusDto);

}
