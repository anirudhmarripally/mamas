package com.MAMA.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.Coupon;
import com.MAMA.Service.CouponService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/coupon")

public class CouponController {

	@Autowired
	CouponService couponService;

	@PostMapping("/create")
	public ResponseEntity<?> createCoupon(@RequestBody Coupon coupon) {
		Coupon coup = this.couponService.createCoupon(coupon);
		return new ResponseEntity<>(coup, HttpStatus.CREATED);
	}

	@GetMapping("/allcoupons")
	public ResponseEntity<?> getAll() {
		List<Coupon> list = this.couponService.getAll();

		if (list == null || list.isEmpty()) {
			return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NOT_FOUND);
		} else {

			return new ResponseEntity<>(list, HttpStatus.OK);
		}
	}

	@GetMapping("/coupon/{userId}")
	public ResponseEntity<?> getAllById(@PathVariable Long userId) {
		List<Coupon> list = this.couponService.getById(userId);
		if (list.isEmpty()) {
			return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NOT_FOUND);
		} else {
			return new ResponseEntity<>(list, HttpStatus.OK);
		}
	}

	@GetMapping("/getcoupon/{couponId}")
	public ResponseEntity<?> getById(@PathVariable Long couponId) {
		Optional<Coupon> opt = this.couponService.getOneById(couponId);
		if (opt.isEmpty()) {
			return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NOT_FOUND);
		} else {
			return new ResponseEntity<>(opt, HttpStatus.OK);
		}
	}

}
