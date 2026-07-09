package com.MAMA.ServiceImpl;

import java.util.List;



import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.MAMA.Models.VendorEnquiry;
import com.MAMA.Models.VendorSubscription;
import com.MAMA.Repo.VendorEnquiryRepo;
import com.MAMA.Service.VendorEnquiryService;
import com.Util.EmailService;
import com.Util.ResourceNotFoundException;

import jakarta.validation.Valid;

@Service
public class VendorEnquiryServiceImpl implements VendorEnquiryService{
//	 @Autowired
//	    private VendorEnquiryRepo vendorEnquiryRepository;

	    @Autowired
	    private EmailService emailService;
	    private VendorEnquiryRepo vendorEnquiryRepository;
	    private final PasswordEncoder passwordEncoder;

	    public VendorEnquiryServiceImpl(VendorEnquiryRepo vendorEnquiryRepository, PasswordEncoder passwordEncoder) {
	        this.vendorEnquiryRepository = vendorEnquiryRepository;
	        this.passwordEncoder = passwordEncoder;
	    }
	    
	    public Optional<VendorEnquiry> getVendorWithPayments(Long vendorId) {
	        return vendorEnquiryRepository.findById(vendorId);
	    }

	    public VendorEnquiry postVendorEnquiry(VendorEnquiry enquiry) {
	        // Save initially to get the generated ID
	        enquiry = vendorEnquiryRepository.save(enquiry);

	        // Generate username and password
	        String name = enquiry.getName().replaceAll("\\s+", "");
	        String prefix = name.length() >= 3 ? name.substring(0, 3) : name;

	        String paddedId = String.format("%04d", enquiry.getVendorId()); // e.g., 1 → "0001"

	        String generatedUsername = prefix + paddedId;


	        Random random = new Random();
	        int rand1 = random.nextInt(10) + 1;
	        int rand2 = random.nextInt(10) + 1;
	        int rand3 = random.nextInt(10) + 1;

	        String generatedPassword = prefix +"@" + rand1 + rand2 + rand3;


	        // Set generated values
	        enquiry.setUsername(generatedUsername);
	        enquiry.setPassword(generatedPassword);

	        // Save updated entity
	        enquiry = vendorEnquiryRepository.save(enquiry);

	        // Send email with details
	        emailService.sendVendorEnquiryEmail(enquiry,generatedPassword);
	        enquiry.setPassword(passwordEncoder.encode(enquiry.getPassword()));
	        return enquiry;
	    }

		@Override
		public void deleteEnquiry(Long vendorid) {
			vendorEnquiryRepository.deleteById(vendorid);
			
		}

		@Override
		public VendorEnquiry updateEnquiry(Long vendorid, @Valid VendorEnquiry enquiry) {
			  return vendorEnquiryRepository.findById(vendorid)
			            .map(existing -> {
			                existing.setName(enquiry.getName());
			                existing.setEmail(enquiry.getEmail());
			                existing.setMobileNumber(enquiry.getMobileNumber());
			                existing.setCity(enquiry.getCity());
			                existing.setBusinessVertical(enquiry.getBusinessVertical());
			                // do NOT regenerate username/password here
			                return vendorEnquiryRepository.save(existing);
			            })
			            .orElseThrow(() -> new RuntimeException("VendorEnquiry not found with id " + vendorid));
		}

		@Override
		public VendorEnquiry getEnquiryById(Long vendorid) {
			return vendorEnquiryRepository.findById(vendorid).orElseThrow(() -> new ResourceNotFoundException("id not found"));
		}

		@Override
		public List<VendorEnquiry> getAllEnquiries() {
			 return vendorEnquiryRepository.findAll();
		}
		   public Optional<VendorEnquiry> login(String username, String password) {
		        return vendorEnquiryRepository.findByUsernameAndPassword(username, password);
		    }
	
		   public boolean isSubscriptionValid(Long vendorId) {
		        VendorEnquiry vendorEnquiry = vendorEnquiryRepository.findById(vendorId)
		                .orElseThrow(() -> new RuntimeException("Vendor not found"));

		        VendorSubscription subscription = vendorEnquiry.getVendorSubscription();
		        return subscription != null && !subscription.isExpired();
		    }

//		@Override
//		public VendorEnquiry createUser(@Valid VendorEnquiry vendorEnquiry) {
//		    if (vendorEnquiryRepository.existsByUsername(vendorEnquiry.getUsername())) {
//		        throw new RuntimeException("Username is already taken!");
//		    }
//
//		    if (vendorEnquiryRepository.existsByEmail(vendorEnquiry.getEmail())) {
//		        throw new RuntimeException("Email is already in use!");
//		    }
//
//		    // Step 1: Save once to generate ID
//		    vendorEnquiry.setEnabled(true); // You can set other default values too
//	    vendorEnquiry = vendorEnquiryRepository.save(vendorEnquiry);
//
//		    // Step 2: Generate username and password based on generated vendorId
//		    String name = vendorEnquiry.getName().replaceAll("\\s+", "");
//		    String prefix = name.length() >= 3 ? name.substring(0, 3) : name;
//		    String paddedId = String.format("%04d", vendorEnquiry.getVendorId()); // now it has a value
//
//		    String generatedUsername = prefix + paddedId;
//
//		    Random random = new Random();
//		    int rand1 = random.nextInt(10) + 1;
//		    int rand2 = random.nextInt(10) + 1;
//		    int rand3 = random.nextInt(10) + 1;
//
//		    String generatedPassword = prefix + "@" + rand1 + rand2 + rand3;
////		    String encodedPassword = passwordEncoder.encode(rawPassword);
//
//		    // Step 3: Update fields
//		    vendorEnquiry.setUsername(generatedUsername);
//		    vendorEnquiry.setPassword(generatedPassword);
//		    vendorEnquiry.setPassword(passwordEncoder.encode(vendorEnquiry.getPassword()));
//
//
//		    vendorEnquiryRepository.save(vendorEnquiry);
//		    // Step 4: Send email with raw password
//		    emailService.sendVendorEnquiryEmail(vendorEnquiry,generatedPassword);
////		    vendorEnquiry.setPassword(passwordEncoder.encode(vendorEnquiry.getPassword()));
//
//		    // Step 5: Save again
//		    return vendorEnquiry;
//		}
		
		@Override
		public VendorEnquiry createUser(VendorEnquiry vendorEnquiry) {

		    boolean isVendor = vendorEnquiry.getParentId() == null;

		    if (vendorEnquiryRepository.existsByUsername(vendorEnquiry.getUsername())) {
		        throw new RuntimeException("Username is already taken!");
		    }

		    if (vendorEnquiryRepository.existsByEmail(vendorEnquiry.getEmail())) {
		        throw new RuntimeException("Email is already in use!");
		    }

		    vendorEnquiry.setEnabled(true);
		    vendorEnquiry.setRole(isVendor ? VendorEnquiry.RoleEnum.VENDOR : VendorEnquiry.RoleEnum.EMPLOYEE);
		    vendorEnquiry = vendorEnquiryRepository.save(vendorEnquiry);

		    String name = vendorEnquiry.getName().replaceAll("\\s+", "");
		    String prefix = name.length() >= 3 ? name.substring(0, 3) : name;
		    String paddedId = String.format("%04d", vendorEnquiry.getVendorId());

		    String generatedUsername = prefix + paddedId;

		    Random random = new Random();
		    String generatedPassword = prefix + "@" + (random.nextInt(10) + 1) + (random.nextInt(10) + 1) + (random.nextInt(10) + 1);

		    vendorEnquiry.setUsername(generatedUsername);
		    vendorEnquiry.setPassword(passwordEncoder.encode(generatedPassword));

		    vendorEnquiryRepository.save(vendorEnquiry);

		    emailService.sendVendorEnquiryEmail(vendorEnquiry, generatedPassword);

		    return vendorEnquiry;
		}


}
