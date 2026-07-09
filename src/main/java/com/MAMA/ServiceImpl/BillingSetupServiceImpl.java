package com.MAMA.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.MAMA.Models.BillingSetup;
import com.MAMA.Models.Vendor;
import com.MAMA.Repo.BillingSetupRepo;
import com.MAMA.Repo.VendorRepo;
import com.MAMA.Service.BillingSetupService;
import com.Util.ResourceNotFoundException;

@Service
public class BillingSetupServiceImpl implements BillingSetupService{

//    private final Controller.BillingSetupController billingSetupController;

    
	@Autowired
	BillingSetupRepo billingSetupRepo;
	
	@Autowired
	VendorRepo vendorRepo;
	
	@Override
	public BillingSetup addCharges(Long vendorId, BillingSetup billingSetup) {
		Vendor vendor = vendorRepo.findById(vendorId).orElseThrow(() -> new ResourceNotFoundException("vendor not found with id "+vendorId));
		billingSetup.setVendor(vendor);
		return billingSetupRepo.save(billingSetup);
	}

	@Override
	public BillingSetup getChargesByVendorId(Long vendorId) {
		BillingSetup billingSetup = billingSetupRepo.findByVendor_VendorId(vendorId).orElseThrow(() -> new ResourceNotFoundException("vendor not found with id: "+vendorId));
		return billingSetup;
	}

	@Override
	public BillingSetup editCharges(Long id, BillingSetup billingSetup) {
		BillingSetup setup = billingSetupRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("id not found"));
		if(billingSetup.getCgst()!=null) {
			setup.setCgst(billingSetup.getCgst());
		}
		if(billingSetup.getCgstType()!=null) {
			setup.setCgstType(billingSetup.getCgstType());
		}
		if(billingSetup.getCgstApply()!=null) {
			setup.setCgstApply(billingSetup.getCgstApply());
		}
		if(billingSetup.getCommissionOnDelivery()!=null) {
			setup.setCommissionOnDelivery(billingSetup.getCommissionOnDelivery());
		}
		if(billingSetup.getCommissionOnDeliveryType()!=null) {
			setup.setCommissionOnDeliveryType(billingSetup.getCommissionOnDeliveryType());
		}
		if(billingSetup.getCommissionOnDeliveryApply()!=null) {
			setup.setCommissionOnDeliveryApply(billingSetup.getCommissionOnDeliveryApply());
		}
		if(billingSetup.getCommissionOnDineIn()!=null) {
			setup.setCommissionOnDineIn(billingSetup.getCommissionOnDineIn());
		}
		if(billingSetup.getCommissionOnDineInType()!=null) {
			setup.setCommissionOnDineInType(billingSetup.getCommissionOnDineInType());
		}
		if(billingSetup.getCommissionOnDineInApply()!=null) {
			setup.setCommissionOnDineInApply(billingSetup.getCommissionOnDineInApply());
		}
		if(billingSetup.getCommissionOnPickUp()!=null) {
			setup.setCommissionOnPickUp(billingSetup.getCommissionOnPickUp());
		}
		if(billingSetup.getCommissionOnPickUpType()!=null) {
			setup.setCommissionOnPickUpType(billingSetup.getCommissionOnPickUpType());
		}
		if(billingSetup.getCommissionOnPickUpApply()!=null) {
			setup.setCommissionOnPickUpApply(billingSetup.getCommissionOnPickUpApply());
		}
		if(billingSetup.getDeliveryCharges()!=null) {
			setup.setDeliveryCharges(billingSetup.getDeliveryCharges());
		}
		if(billingSetup.getDeliveryChargesType()!=null) {
			setup.setDeliveryChargesType(billingSetup.getDeliveryChargesType());
		}
		if(billingSetup.getDeliveryChargesApply()!=null) {
			setup.setDeliveryChargesApply(billingSetup.getDeliveryChargesApply());
		}
		if(billingSetup.getServiceCharges()!=null) {
			setup.setServiceCharges(billingSetup.getServiceCharges());
		}
		if(billingSetup.getServiceChargesType()!=null) {
			setup.setServiceChargesType(billingSetup.getServiceChargesType());
		}
		if(billingSetup.getServiceChargesApply()!=null) {
			setup.setServiceChargesApply(billingSetup.getServiceChargesApply());
		}
		if(billingSetup.getDiscountApply()!=null) {
			setup.setDiscountApply(billingSetup.getDiscountApply());
		}
		if(billingSetup.getDiscount()!=null) {
			setup.setDiscount(billingSetup.getDiscount());
		}
		if(billingSetup.getDiscountType()!=null) {
			setup.setDiscountType(billingSetup.getDiscountType());
		}
		if(billingSetup.getSgst()!=null) {
			setup.setSgst(billingSetup.getSgst());
		}
		if(billingSetup.getSgstType()!=null) {
			setup.setSgstType(billingSetup.getSgstType());
		}
		if(billingSetup.getSgstApply()!=null) {
			setup.setSgstApply(billingSetup.getSgstApply());
		}
		if(billingSetup.getPackingCharges()!=null) {
			setup.setPackingCharges(billingSetup.getPackingCharges());
		}
		if(billingSetup.getPackingChargesType()!=null) {
			setup.setPackingChargesType(billingSetup.getPackingChargesType());
		}
		if(billingSetup.getPackingChargesApply()!=null) {
			setup.setPackingChargesApply(billingSetup.getPackingChargesApply());
		}
		if(billingSetup.getPlatformFeeDelivery()!=null) {
			setup.setPlatformFeeDelivery(billingSetup.getPlatformFeeDelivery());
		}
		if(billingSetup.getPlatformFeeDeliveryType()!=null) {
			setup.setPlatformFeeDeliveryType(billingSetup.getPlatformFeeDeliveryType());
		}
		if(billingSetup.getPlatformFeeDeliveryApply()!=null) {
			setup.setPlatformFeeDeliveryApply(billingSetup.getPlatformFeeDeliveryApply());
		}
		if(billingSetup.getPlatformFeeDineIn()!=null) {
			setup.setPlatformFeeDineIn(billingSetup.getPlatformFeeDineIn());
		}
		if(billingSetup.getPlatformFeeDineInType()!=null) {
			setup.setPlatformFeeDineInType(billingSetup.getPlatformFeeDineInType());
		}
		if(billingSetup.getPlatformFeeDineInApply()!=null) {
			setup.setPlatformFeeDineInApply(billingSetup.getPlatformFeeDineInApply());
		}
		if(billingSetup.getPlatformFeePickUp()!=null) {
			setup.setPlatformFeePickUp(billingSetup.getPlatformFeePickUp());
		}
		if(billingSetup.getPlatformFeePickUpType()!=null) {
			setup.setPlatformFeePickUpType(billingSetup.getPlatformFeePickUpType());
		}
		if(billingSetup.getPlatformFeePickUpApply()!=null) {
			setup.setPlatformFeePickUpApply(billingSetup.getPlatformFeePickUpApply());
		}
		
		return billingSetupRepo.save(setup);
	}

	@Override
	public List<BillingSetup> getAllBilling() {
		// TODO Auto-generated method stub
		return billingSetupRepo.findAll();
	}

	@Override
	public BillingSetup getBillingById(Long id) {
		BillingSetup setup = billingSetupRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("id not found"));
		return setup;
	}

}
