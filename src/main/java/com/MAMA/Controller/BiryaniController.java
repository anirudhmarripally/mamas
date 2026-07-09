//package com.MAMA.Controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.MAMA.Models.Biryani;
//import com.MAMA.Service.BiryaniService;
//
//@CrossOrigin(origins = "*")
//@RestController
//@RequestMapping("/biryani")
//
//public class BiryaniController {
//	
//	@Autowired
//	BiryaniService biryaniService;
//	
//	@PostMapping("/add")
//	public ResponseEntity<Biryani> addBiryani(@RequestBody Biryani biryani) {
//		Biryani biry = this.biryaniService.addbiryani(biryani);
//		return new ResponseEntity<>(biry, HttpStatus.OK);
//	}
//	
//	@GetMapping("/getall")
//	public ResponseEntity<List<Biryani>> getbiryani () {
//		List<Biryani> get = this.biryaniService.getbiryani();
//		return new ResponseEntity<>(get, HttpStatus.OK);
//		
//	}
//
//}
