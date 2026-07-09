package com.MAMA.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.Vendor;
import com.MAMA.Models.VendorEnquiry;
import com.MAMA.Repo.VendorEnquiryRepo;
import com.MAMA.Repo.VendorRepo;
import com.MAMA.Service.VendorService;
import com.Util.ResourceNotFoundException;

@Service
public class VendorServiceImpl implements VendorService {

	@Autowired
	VendorRepo vendorRepo;
	@Autowired
	VendorEnquiryRepo enquiryRepo;
	@Override
	public Vendor createVendor(Long id,Vendor entity) {
		VendorEnquiry enquiry = enquiryRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("id not found"));
		entity.setVendorId(enquiry.getVendorId());
		entity.setUserName(enquiry.getUsername());
		entity.setPassword(enquiry.getPassword());
		return vendorRepo.save(entity);
	}
	@Override
	public Vendor getVendorById(Long vendorId) {
		Vendor vendor = vendorRepo.findById(vendorId).orElseThrow(() -> new ResourceNotFoundException("vendorId not found"));
		return vendor;
	}
	@Override
	public List<Vendor> getAllVendors() {
		
		return vendorRepo.findAll();
	}
	@Override
	public void deleteVendorById(Long vendorId) {
		Vendor vendor = vendorRepo.findById(vendorId).orElseThrow(() -> new ResourceNotFoundException("vendorId not found"));
		vendorRepo.delete(vendor);;
	}
	@Override
	public Vendor editVendorById(Long vendorId, Vendor updatedVendor) {
		Vendor existing = vendorRepo.findById(vendorId).orElseThrow(() -> new ResourceNotFoundException("vendorId not found"));;
	       existing.setHolderName(updatedVendor.getHolderName());
	       existing.setAccountNumber(updatedVendor.getAccountNumber());
	       existing.setBranchName(updatedVendor.getBranchName());
	       existing.setPassbook(updatedVendor.getPassbook());
	       existing.setIfscCode(updatedVendor.getIfscCode());
	       existing.setLocation(updatedVendor.getLocation());
	       existing.setAddressLine(updatedVendor.getAddressLine());
	       existing.setCity(updatedVendor.getCity());
	       existing.setDoorNumber(updatedVendor.getDoorNumber());
	       existing.setLandMark(updatedVendor.getLandMark());
	       existing.setState(updatedVendor.getState());
	       existing.setPincode(updatedVendor.getPincode());
	       existing.setVendorType(updatedVendor.getVendorType());
	       existing.setBusinessVertical(updatedVendor.getBusinessVertical());
	       existing.setRegisteredName(updatedVendor.getRegisteredName());
	       existing.setRegisteredNameStatus(updatedVendor.isRegisteredNameStatus());
	       existing.setBusinessPlan(updatedVendor.getBusinessPlan());
	       existing.setBusinessPlanStatus(updatedVendor.isBusinessPlanStatus());
	       existing.setType(updatedVendor.getType());
	       existing.setTypeStatus(updatedVendor.isTypeStatus());
	       existing.setOwnerName(updatedVendor.getOwnerName());
	       existing.setOwnerNameStatus(updatedVendor.isOwnerNameStatus());
	       existing.setMobileNumber(updatedVendor.getMobileNumber());
	       existing.setMobileNumberStatus(updatedVendor.isMobileNumberStatus());
	       existing.setEmail(updatedVendor.getEmail());
	       existing.setEmailStatus(updatedVendor.isEmailStatus());
	       existing.setAadharPhotoBack(updatedVendor.getAadharPhotoBack());
	       existing.setAadharPhotoFront(updatedVendor.getAadharPhotoFront());
	       existing.setAadharNumber(updatedVendor.getAadharNumber());
	       existing.setAadharNumberStatus(updatedVendor.isAadharNumberStatus());
	       existing.setPanCardNumber(updatedVendor.getPanCardNumber());
	       existing.setPanCard(updatedVendor.getPanCard());
	       existing.setPanCardStatus(updatedVendor.isPanCardStatus());
	       existing.setWebsiteName(updatedVendor.getWebsiteName());
	       existing.setGstNumber(updatedVendor.getGstNumber());
	       existing.setGstNumberStatus(updatedVendor.isGstNumberStatus());
	       existing.setRegisteredDocumentsBack(updatedVendor.getRegisteredDocumentsBack());
	       existing.setRegisteredDocumentsFront(updatedVendor.getRegisteredDocumentsFront());
//	        existing.setRegisteredDocuments(updatedVendor.getRegisteredDocuments());
	       existing.setRegisteredDocumentsStatus(updatedVendor.isRegisteredDocumentsStatus());
	       existing.setTradeLicense(updatedVendor.getTradeLicense());
	       existing.setTradeLicenseStatus(updatedVendor.isTradeLicenseStatus());
	       existing.setTradeLicenseStartDate(updatedVendor.getTradeLicenseStartDate());
	       existing.setTradeLicenseEndDate(updatedVendor.getTradeLicenseEndDate());
	       existing.setFssaiLicense(updatedVendor.getFssaiLicense());
	       existing.setFssaiLicenseStatus(updatedVendor.isFssaiLicenseStatus());
	       existing.setFssaiStartDate(updatedVendor.getFssaiStartDate());
	       existing.setFssaiEndDate(updatedVendor.getFssaiEndDate());
	       existing.setLabourLicense(updatedVendor.getLabourLicense());
	       existing.setLabourLicenseStatus(updatedVendor.isLabourLicenseStatus());
	       existing.setLabourStartDate(updatedVendor.getLabourStartDate());
	       existing.setLabourEndDate(updatedVendor.getLabourEndDate());
	       existing.setRemarks(updatedVendor.getRemarks());
	       return vendorRepo.save(existing);
	
	}
	
	

	
//	   public Optional<Vendor> login(String userName, String password) {
//	        return vendorRepo.findByUserNameAndPassword(userName, password);
//	    }
	   


}
