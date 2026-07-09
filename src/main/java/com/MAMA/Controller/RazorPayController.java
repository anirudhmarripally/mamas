package com.MAMA.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.RazorPayEntity;
import com.MAMA.Service.RazorPayService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("razorpay")
public class RazorPayController {
	@Autowired
	RazorPayService razorPayService;
	@PostMapping("/create")
	public ResponseEntity<?> createRazorPayEntity(@RequestBody RazorPayEntity razorPayEntity) {
		try {
			RazorPayEntity saved = razorPayService.saveEntity(razorPayEntity);
			return ResponseEntity.ok(saved);
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ex.getMessage());
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body("Failed to create RazorPayEntity");
		}
	}
}
