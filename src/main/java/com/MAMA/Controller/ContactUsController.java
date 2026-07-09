package com.MAMA.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.ContactUs;
import com.MAMA.Service.ContactUsService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/contactus")

public class ContactUsController {

	@Autowired
	ContactUsService contactUsService;

	@PostMapping("/form")
	public ResponseEntity<?> addDetails(@RequestBody ContactUs contactUs) {
		try {
			this.contactUsService.addDetails(contactUs);
			return new ResponseEntity<>("Details are saved in the database", HttpStatus.OK);
		} catch (Exception e) {
			System.err.println("Error adding contact details: " + e.getMessage());
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

		}

	}

}
