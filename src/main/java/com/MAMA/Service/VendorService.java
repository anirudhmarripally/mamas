package com.MAMA.Service;

import java.util.List;
import java.util.Optional;

import com.MAMA.Models.Vendor;

public interface VendorService {

	Vendor createVendor(Long id, Vendor entity);

	Vendor getVendorById(Long vendorId);

	List<Vendor> getAllVendors();

	void deleteVendorById(Long vendorId);

	Vendor editVendorById(Long vendorId, Vendor updatedVendor);
//
//	 Optional<Vendor> login(String userName, String password);

	    

}
