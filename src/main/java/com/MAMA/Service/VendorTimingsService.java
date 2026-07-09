package com.MAMA.Service;

import java.util.List;

import com.MAMA.Models.VendorTimings;

public interface VendorTimingsService {
	VendorTimings getTimingsById(Long id);
	List<VendorTimings> getAllTimings();
	VendorTimings editTimings(Long id, VendorTimings vendorTimings);
	VendorTimings addTimings(Long vendorId, VendorTimings vendorTimings);
	void deleteTimingById(Long id);
	List<VendorTimings> getTimingsByVendor(Long vendorId);
}

