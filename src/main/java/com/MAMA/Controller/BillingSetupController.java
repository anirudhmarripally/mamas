package com.MAMA.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.BillingSetup;
import com.MAMA.Service.BillingSetupService;

@RestController
@RequestMapping("/billing")
public class BillingSetupController {

	@Autowired
	BillingSetupService setupService;
	
	@PostMapping("/add/charges/{vendorId}")
	public ResponseEntity<BillingSetup> addCharges(@PathVariable Long vendorId,@RequestBody BillingSetup billingSetup){
		BillingSetup setup = setupService.addCharges(vendorId,billingSetup);
		return new ResponseEntity<>(setup, HttpStatus.CREATED);
	}
	@GetMapping("/get/{vendorId}")
	public ResponseEntity<?> getChargesByVendorId(@PathVariable Long vendorId){
		BillingSetup setup = setupService.getChargesByVendorId(vendorId);
		return ResponseEntity.ok(setup);
	}
	@PutMapping("/edit/{id}")
	public ResponseEntity<?> editCharges(@PathVariable Long id,@RequestBody BillingSetup billingSetup){
		BillingSetup setup = setupService.editCharges(id,billingSetup);
		return new ResponseEntity<>(setup, HttpStatus.OK);
	}
	@GetMapping("/all")
	public ResponseEntity<?> getAllBilling(){
		List<BillingSetup> setup = setupService.getAllBilling();
		return ResponseEntity.ok(setup);
	}
	@GetMapping("/{id}")
	public ResponseEntity<BillingSetup> getBillingById(@PathVariable Long id){
		BillingSetup billingSetup = setupService.getBillingById(id);
		return ResponseEntity.ok(billingSetup);
	}

}
