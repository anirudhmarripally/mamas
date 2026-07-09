package com.MAMA.Service;

import java.util.List;

import com.MAMA.Models.BillingSetup;

public interface BillingSetupService {

	BillingSetup addCharges(Long vendorId, BillingSetup billingSetup);

	BillingSetup getChargesByVendorId(Long vendorId);

	BillingSetup editCharges(Long id, BillingSetup billingSetup);

	List<BillingSetup> getAllBilling();

	BillingSetup getBillingById(Long id);

}
