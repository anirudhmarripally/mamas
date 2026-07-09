package com.MAMA.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.Advertaisment;
import com.MAMA.Service.AdvertaismentService;
import com.Util.ResourceNotFoundException;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/advertaisment")

public class AdvertaismentController {

	@Autowired
	AdvertaismentService advertaismentService;

	@PostMapping("/add")
	public ResponseEntity<?> add(@RequestBody Advertaisment advertaisment) {
		Advertaisment adv = this.advertaismentService.add(advertaisment);
		return new ResponseEntity<>(adv, HttpStatus.OK);
	}

	@GetMapping("/getall")
	public ResponseEntity<?> getall() {
		List<Advertaisment> list = this.advertaismentService.getall();
		if (list == null) {
			return new ResponseEntity<>("Advertaisments Are Not Presented in the Table", HttpStatus.NOT_FOUND);
		} else {
			return new ResponseEntity<>(list, HttpStatus.OK);
		}
	}

	@DeleteMapping("/delete/{advId}")
	public ResponseEntity<?> deleteAdvertaisment(@PathVariable Long advId) {
		try {
			boolean isDeleted = this.advertaismentService.deleteAdvertaisment(advId);

			if (isDeleted) {
				return new ResponseEntity<>("Advertisement deleted successfully with ID: " + advId, HttpStatus.OK);
			} else {
				return new ResponseEntity<>("Advertisement not found with ID: " + advId, HttpStatus.NOT_FOUND);
			}
		} catch (ResourceNotFoundException e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			return new ResponseEntity<>("An error occurred while deleting the advertisement.",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
