package com.MAMA.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Helper.EnumCollections.PaymentMethod;
import com.MAMA.Models.CashBilling;
import com.MAMA.Models.Orders;
import com.MAMA.Paylods.CashBillingStatusDto;
import com.MAMA.Repo.CashBillingRepo;
import com.MAMA.Repo.OrdersRepo;
import com.MAMA.Service.CashBillingService;
import com.Util.ResourceNotFoundException;

@Service
public class CashBillingServiceImpl implements CashBillingService{
	
	@Autowired
	CashBillingRepo cashBillingRepo;
	
	@Autowired
	OrdersRepo ordersRepo;

	@Override
	public CashBilling addBilling(Long orderId, CashBilling cashBilling) {
		Orders order = ordersRepo.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("orderId  not found"));
		
		if (order.getPaymentMethod() != PaymentMethod.Cash) {
	        throw new RuntimeException("Payment method is not cash.");
	    }

	    double paid = calculateTotalCash(cashBilling);
	    double returnAmount = paid - order.getGrandTotal();

	    if (returnAmount < 0) {
	        throw new RuntimeException("Insufficient payment");
	    }

	    CashBilling billing = new CashBilling();
	    billing.setOrderId(orderId);
	    billing.setGrandTotal(order.getGrandTotal());
	    billing.setPaid(paid);
	    billing.setReturnMoney(returnAmount);

	    // Set denominations
	    billing.setOneRupee(cashBilling.getOneRupee());
	    billing.setTwoRupee(cashBilling.getTwoRupee());
	    billing.setFiveRupee(cashBilling.getFiveRupee());
	    billing.setTenRupee(cashBilling.getTenRupee());
	    billing.setTwentyRupee(cashBilling.getTwentyRupee());
	    billing.setFiftyRupee(cashBilling.getFiftyRupee());
	    billing.setHundredRupee(cashBilling.getHundredRupee());
	    billing.setTwoHundredRupee(cashBilling.getTwoHundredRupee());
	    billing.setFiveHundredRupee(cashBilling.getFiveHundredRupee());
	    billing.setTwoThousandRupee(cashBilling.getTwoThousandRupee());

	    return cashBillingRepo.save(billing);
	}
	public double calculateTotalCash(CashBilling req) {
	    return (1 * req.getOneRupee()) +
	           (2 * req.getTwoRupee()) +
	           (5 * req.getFiveRupee()) +
	           (10 * req.getTenRupee()) +
	           (20 * req.getTwentyRupee()) +
	           (50 * req.getFiftyRupee()) +
	           (100 * req.getHundredRupee()) +
	           (200 * req.getTwoHundredRupee()) +
	           (500 * req.getFiveHundredRupee()) +
	           (2000 * req.getTwoThousandRupee());
	}
	@Override
	public CashBilling getByOrderId(Long orderId) {
		CashBilling billing = cashBillingRepo.findByOrderId(orderId);
		return billing;
	}
	@Override
	public CashBilling getById(Long id) {
		CashBilling billing = cashBillingRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("id not found: "+id));
		return billing;
	}
	@Override
	public List<CashBilling> getAll() {
		
		return cashBillingRepo.findAll();
	}
	@Override
	public CashBilling editStatus(Long id, CashBillingStatusDto statusDto) {
		CashBilling cash = cashBillingRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("id not found: "+id));
		cash.setPaymentStatus(statusDto.getPaymentStatus());
		return cashBillingRepo.save(cash);
	}


}
