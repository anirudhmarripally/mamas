package com.MAMA.Service;

import java.util.List;

import com.MAMA.Models.Advertaisment;

public interface AdvertaismentService {

	Advertaisment add(Advertaisment advertaisment);

	List<Advertaisment> getall();

	boolean deleteAdvertaisment(Long advId);

}
