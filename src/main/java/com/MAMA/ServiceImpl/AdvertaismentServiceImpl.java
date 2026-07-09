package com.MAMA.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.Advertaisment;
import com.MAMA.Repo.AdvertaismentRepo;
import com.MAMA.Service.AdvertaismentService;
import com.Util.ResourceNotFoundException;

@Service
public class AdvertaismentServiceImpl implements AdvertaismentService {

	@Autowired
	AdvertaismentRepo advertaismentRepo;

	@Override
	public Advertaisment add(Advertaisment advertaisment) {
		Advertaisment adv = this.advertaismentRepo.save(advertaisment);
		return adv;
	}

	@Override
	public List<Advertaisment> getall() {
		List<Advertaisment> list = this.advertaismentRepo.findAll();
		return list;
	}

	@Override
	public boolean deleteAdvertaisment(Long advId) {
		Optional<Advertaisment> adv = this.advertaismentRepo.findById(advId);
		if (adv.isPresent()) {
			advertaismentRepo.deleteById(advId);
			return true;
		} else {
			throw new ResourceNotFoundException("Advertaisment not found with ID: " + advId);
		}
	}

}
