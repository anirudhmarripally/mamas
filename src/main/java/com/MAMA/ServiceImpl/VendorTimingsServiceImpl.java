package com.MAMA.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.Vendor;
import com.MAMA.Models.VendorTimings;
import com.MAMA.Repo.VendorRepo;
import com.MAMA.Repo.VendorTimingsRepo;
import com.MAMA.Service.VendorTimingsService;
import com.Util.ResourceNotFoundException;

@Service
public class VendorTimingsServiceImpl implements VendorTimingsService{
	
	@Autowired
	VendorTimingsRepo timingsRepo;
	@Autowired
	VendorRepo vendorRepo;
	@Override
	public VendorTimings addTimings(Long vendorId,VendorTimings vendorTimings) {
		
		Vendor vendor = vendorRepo.findById(vendorId).orElseThrow(() -> new ResourceNotFoundException("vendor id not found"));
		vendorTimings.setVendorId(vendor.getVendorId());
		return timingsRepo.save(vendorTimings);
	}
	@Override
	public VendorTimings getTimingsById(Long id) {
		VendorTimings vendor = timingsRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("id not found"));
		return vendor;
	}
	@Override
	public List<VendorTimings> getAllTimings() {
		// TODO Auto-generated method stub
		return timingsRepo.findAll();
	}
	@Override
	public VendorTimings editTimings(Long id, VendorTimings vendorTimings) {
		VendorTimings vendor = timingsRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("id not found"));
		vendor.setDay(vendorTimings.getDay());
		vendor.setLastTime(vendorTimings.getLastTime());
		vendor.setStartTime(vendorTimings.getStartTime());
		vendor.setRestaurantStatus(vendorTimings.getRestaurantStatus());
		return timingsRepo.save(vendor);
	}
	@Override
	public void deleteTimingById(Long id) {
		VendorTimings vendor = timingsRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("id not found"));
		
		timingsRepo.delete(vendor);
	}
	@Override
	public List<VendorTimings> getTimingsByVendor(Long vendorId) {
		List<VendorTimings> vendor = timingsRepo.findByVendorId(vendorId);
		
		return vendor;
	}
}

