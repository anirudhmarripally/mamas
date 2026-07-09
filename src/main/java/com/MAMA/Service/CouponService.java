package com.MAMA.Service;

import java.util.List;
import java.util.Optional;

import com.MAMA.Models.Coupon;

public interface CouponService {

	Coupon createCoupon(Coupon coupon);

	List<Coupon> getAll();

	List<Coupon> getById(Long userId);

	Optional<Coupon> getOneById(Long couponId);

}
