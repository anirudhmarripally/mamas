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

import com.MAMA.Models.CashBilling;
import com.MAMA.Paylods.CashBillingStatusDto;
import com.MAMA.Service.CashBillingService;

@RestController
@RequestMapping("/cash-billing")
public class CashBillingController {

	@Autowired
	CashBillingService cashBillingService;
	
	@PostMapping("/addCash/{orderId}")
	public ResponseEntity<?> addBilling(@PathVariable Long orderId,@RequestBody CashBilling cashBilling){
		CashBilling billing = cashBillingService.addBilling(orderId,cashBilling);
		return new ResponseEntity<>(billing, HttpStatus.CREATED);
	}
	@GetMapping("/order/{orderId}")
	public ResponseEntity<?> getByOrderId(@PathVariable Long orderId){
		CashBilling billing = cashBillingService.getByOrderId(orderId);
		return ResponseEntity.ok(billing);
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getById(@PathVariable Long id){
		CashBilling billing = cashBillingService.getById(id);
		return ResponseEntity.ok(billing);
	}
	@GetMapping("/getall")
	public ResponseEntity<?> getAll(){
		List<CashBilling> billings = cashBillingService.getAll();
		return ResponseEntity.ok(billings);
	}
	@PutMapping("/status/{id}")
	public ResponseEntity<?> editStatus(@PathVariable Long id,@RequestBody CashBillingStatusDto statusDto){
		CashBilling dto = cashBillingService.editStatus(id,statusDto);
		return new ResponseEntity<>(dto,HttpStatus.OK);
	}
}
