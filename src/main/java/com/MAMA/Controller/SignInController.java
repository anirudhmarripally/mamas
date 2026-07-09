//package com.MAMA.Controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.MAMA.Paylods.LoginDto;
//import com.MAMA.Service.SignInService;
//import com.Util.JwtUtil;
//import com.Util.LoginResponse;
//
//@CrossOrigin(origins = "*")
//@RestController
//@RequestMapping("/authentication")
//
//public class SignInController {
//	
//	
//	@Autowired
//	SignInService signInService;
//
//	@Autowired
//	private JwtUtil jwtUtil;
//
//	@PostMapping("/login")
//	public ResponseEntity<?> login(@RequestBody LoginDto loginDto) {
//		boolean isAuthenticated = signInService.authenticate(loginDto.getUsername(), loginDto.getPassword());
//
//		if (isAuthenticated) {
//			try {
//				String token = jwtUtil.generateToken(loginDto.getUsername());
//				LoginResponse response = new LoginResponse("Login Successful", token);
//				return ResponseEntity.ok(response);
//			} catch (Exception e) {
//				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error generating token");
//			}
//		} else {
//			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
//		}
//	}
//
//}
