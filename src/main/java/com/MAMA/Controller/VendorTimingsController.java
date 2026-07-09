package com.MAMA.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.VendorTimings;
import com.MAMA.Service.VendorTimingsService;

@RestController
@RequestMapping("/timings")
public class VendorTimingsController {
	@Autowired
	VendorTimingsService timingsService;
	
	@PostMapping("/daytimings/{vendorId}")
	public ResponseEntity<VendorTimings> addTime(@PathVariable Long vendorId,@RequestBody VendorTimings vendorTimings){
		VendorTimings vendor = timingsService.addTimings(vendorId,vendorTimings);
		return new ResponseEntity<>(vendor,HttpStatus.CREATED);
	}
	@GetMapping("/gettimings/{id}")
	public ResponseEntity<VendorTimings> getTimingsById(@PathVariable Long id){
		VendorTimings vendor = timingsService.getTimingsById(id);
		return ResponseEntity.ok(vendor);
	}
	@GetMapping("/get/timings/{vendorId}")
	public ResponseEntity<?> getTimingsByVendor(@PathVariable Long vendorId){
		List<VendorTimings> vendor = timingsService.getTimingsByVendor(vendorId);
		return ResponseEntity.ok(vendor);
	}
	@GetMapping("/getall")
	public ResponseEntity<List<VendorTimings>> getAllTimings(){
		List<VendorTimings> vendor = timingsService.getAllTimings();
		return ResponseEntity.ok(vendor);
	}
	@PutMapping("/edit/timings/{id}")
	public ResponseEntity<VendorTimings> editTimings(@PathVariable Long id,@RequestBody VendorTimings vendorTimings){
		VendorTimings vendor = timingsService.editTimings(id,vendorTimings);
		return new ResponseEntity<>(vendor,HttpStatus.ACCEPTED);
	}
	@DeleteMapping("/delete/day/timings/{id}")
	public ResponseEntity<?> deleteTimingById(@PathVariable Long id){
		timingsService.deleteTimingById(id);
		return ResponseEntity.ok("deleted successfully with id: "+id);
	}
}

