package com.MAMA.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.Coupon;
import com.MAMA.Repo.CouponRepo;
import com.MAMA.Repo.UserRepo;
import com.MAMA.Service.CouponService;
import com.Util.ResourceNotFoundException;

@Service
public class CouponServiceImpl implements CouponService {

	@Autowired
	CouponRepo couponRepo;

	@Autowired
	UserRepo userRepo;

	@Override
	public Coupon createCoupon(Coupon coupon) {
		// Check if the user exists
		userRepo.findById(coupon.getUserId())
				.orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + coupon.getUserId()));

		// Save the coupon if user exists
		return couponRepo.save(coupon);
	}

	@Override
	public List<Coupon> getAll() {
		List<Coupon> list = this.couponRepo.findAll();
		return list;
	}

	@Override
	public List<Coupon> getById(Long userId) {
		List<Coupon> list = this.couponRepo.findAllByUserId(userId);
		return list;
	}

	@Override
	public Optional<Coupon> getOneById(Long couponId) {
		Optional<Coupon> opt = this.couponRepo.findById(couponId);
		return opt;
	}

}
