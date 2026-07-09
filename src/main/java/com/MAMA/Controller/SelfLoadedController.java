package com.MAMA.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.SelfLoadedEntity;
import com.MAMA.Paylods.PaymentStatusDto;
import com.MAMA.Service.SelfLoadedService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/selfloaded")

public class SelfLoadedController {

	@Autowired
	SelfLoadedService selfLoadedService;

	@PostMapping("/add")
	public ResponseEntity<?> addAmount(@RequestBody SelfLoadedEntity selfLoadedEntity) {
		SelfLoadedEntity entity = this.selfLoadedService.addAmount(selfLoadedEntity);
		return new ResponseEntity<>(entity, HttpStatus.CREATED);
	}

	@PutMapping("/edtstatus/{selfId}")
	public ResponseEntity<?> editStatus(@RequestBody PaymentStatusDto paymentStatusDto, @PathVariable Long selfId) {
		PaymentStatusDto dto = this.selfLoadedService.editById(paymentStatusDto, selfId);
		return new ResponseEntity<>(dto, HttpStatus.OK);
	}

}
