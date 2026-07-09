package com.MAMA.Service;

import java.util.List;
import java.util.Optional;

import com.MAMA.Models.Vendor;
import com.MAMA.Models.VendorEnquiry;

import jakarta.validation.Valid;

public interface VendorEnquiryService {

	VendorEnquiry postVendorEnquiry(VendorEnquiry enquiry);

	void deleteEnquiry(Long vendorid);

	VendorEnquiry updateEnquiry(Long vendorid, @Valid VendorEnquiry enquiry);

	VendorEnquiry getEnquiryById(Long vendorid);

//	Object getAllEnquiries();

//	List<VendorEnquiry> getAllEnquiries();

	List<VendorEnquiry> getAllEnquiries();
	

	 Optional<VendorEnquiry> login(String userName, String password);
	 Optional<VendorEnquiry> getVendorWithPayments(Long vendorId);
	 boolean isSubscriptionValid(Long vendorId);

	VendorEnquiry createUser(@Valid VendorEnquiry vendorEnquiry);

}
