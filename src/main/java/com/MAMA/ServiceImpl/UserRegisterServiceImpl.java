package com.MAMA.ServiceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.MAMA.Helper.EnumCollections.Role;
import com.MAMA.Models.Cart;
import com.MAMA.Models.Coupon;
import com.MAMA.Models.User;
import com.MAMA.Models.Wallet;
import com.MAMA.Models.WalletTransaction;
import com.MAMA.Paylods.DeliveryPartnerDto;
import com.MAMA.Paylods.UserProfileEditDto;
import com.MAMA.Paylods.UserRegistrationDto;
import com.MAMA.Paylods.UsersGetAllDto;
import com.MAMA.Repo.AddressesRepo;
import com.MAMA.Repo.CartItemsRepo;
import com.MAMA.Repo.CartRepo;
import com.MAMA.Repo.CheckoutRepo;
import com.MAMA.Repo.CouponRepo;
import com.MAMA.Repo.FavouriteRepo;
import com.MAMA.Repo.OrdersRepo;
import com.MAMA.Repo.UserRepo;
import com.MAMA.Repo.WalletRepo;
import com.MAMA.Repo.WalletTransactionRepo;
import com.MAMA.Service.UserRegisterService;
import com.Util.ResourceNotFoundException;

import jakarta.transaction.Transactional;

@Service
public class UserRegisterServiceImpl implements UserRegisterService {

	@Autowired
	UserRepo userrepo;

	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	JavaMailSender javaMailSender;

	@Autowired
	WalletRepo walletRepo;

	@Autowired
	WalletTransactionRepo transactionRepo;

	@Autowired
	CouponRepo couponRepo;

	@Autowired
	AddressesRepo addressRepo;

	@Autowired
	CartRepo cartRepo;

	@Autowired
	CheckoutRepo checkoutRepo;

	@Autowired
	FavouriteRepo favouriteRepo;

	@Autowired
	OrdersRepo ordersRepo;

	@Autowired
	CartItemsRepo cartItemsRepo;

	@Override
	public User RegisterNewUser(UserRegistrationDto registrationDto) {
		if (registrationDto.getEmailId() == null && registrationDto.getMobileNumber() == null) {
			throw new IllegalArgumentException("Either email or mobile must be provided");
		}

		// Check if email or mobile already exists
		boolean emailExists = registrationDto.getEmailId() != null
				&& userrepo.findByEmailId(registrationDto.getEmailId()) != null;
		boolean mobileExists = registrationDto.getMobileNumber() != null
				&& userrepo.findByMobileNumber(registrationDto.getMobileNumber()) != null;

		// If both exist, return a combined message
		if (emailExists && mobileExists) {
			throw new IllegalArgumentException("Email Id and mobile number are already in use");
		} else if (emailExists) {
			throw new IllegalArgumentException("EmailId is already in use");
		} else if (mobileExists) {
			throw new IllegalArgumentException("Mobile number is already in use");
		}

		// Create a new User entity
		User user = new User();
		user.setUserName(registrationDto.getUserName());
		user.setPassword(passwordEncoder.encode(registrationDto.getPassword()));
		user.setEmailId(registrationDto.getEmailId());
		user.setMobileNumber(registrationDto.getMobileNumber());
		user.setRole(registrationDto.getRole());

		// Save the user
		User savedUser = userrepo.save(user);

		Wallet wallet = new Wallet();
		wallet.setUserId(savedUser.getUserId()); // Set the userId to the newly registered user's id
		wallet.setBalance(10.0); // Set initial balance to ₹10
		walletRepo.save(wallet); // Save the wallet to the database

		WalletTransaction transaction = new WalletTransaction();
		transaction.setUserId(savedUser.getUserId());
		transaction.setAmount(10.0); // Amount for registration bonus
		transaction.setTransactionType("REGISTRATION_BONUS"); // Set type as "REGISTRATION_BONUS"
		transaction.setTransactionDate(LocalDateTime.now());

		transactionRepo.save(transaction);

		// Assign "FIRSTUSER" coupon to the new user (No expiry)
		Coupon coupon = new Coupon();
		coupon.setUserId(savedUser.getUserId()); // Assigning coupon to the user
		coupon.setCouponCode("FIRSTUSER"); // Fixed coupon code
		coupon.setDiscount(10.0); // 10% discount
		couponRepo.save(coupon); // Save the coupon in the database

		Coupon checkCoupon = couponRepo.findByUserIdAndCouponCode(savedUser.getUserId(), "FIRSTUSER");
		if (checkCoupon != null) {
			System.out.println("Coupon successfully saved: " + checkCoupon.getCouponCode());
		} else {
			System.out.println("Coupon save failed!");
		}

		// Send confirmation email if email exists
		if (savedUser.getEmailId() != null) {
			sendRegistrationEmail(savedUser);
		}

		return savedUser;
	}

//	private void sendRegistrationEmail(User user) {
//		SimpleMailMessage mailMessage = new SimpleMailMessage();
//		mailMessage.setTo(user.getEmailId());
//		mailMessage.setSubject("Welcome to MaaMaa's House");
//		mailMessage.setText("Dear " + user.getUserName()
//				+ ",\n\nThank you for registering with MaaMaa's House application!\n\n Enjoy The Wide Range Of Food Varities,\n In MaaMaa's House");
//
//		javaMailSender.send(mailMessage);
//	}

	private void sendRegistrationEmail(User user) {
		SimpleMailMessage mailMessage = new SimpleMailMessage();
		mailMessage.setTo(user.getEmailId());
		mailMessage.setSubject("Welcome to MaaMaa's House");
		mailMessage.setText(
				"Dear " + user.getUserName() + ",\n\nThank you for registering with MaaMaa's House application!\n\n"
						+ "🎉 As a welcome gift, you have received a **10% discount coupon**!\n\n"
						+ "**Coupon Code: FIRSTUSER**\n" + "Use this code at checkout to get your discount.\n\n"
						+ "Enjoy the wide range of food varieties at MaaMaa's House! 🍽️\n\n"
						+ "Best Regards,\nMaaMaa's House Team");

		javaMailSender.send(mailMessage);
	}

//	@Override
//	public User RegisterNewUser(UserRegistrationDto registrationDto) {
//		if (registrationDto.getEmailId() == null && registrationDto.getMobileNumber() == null) {
//			throw new IllegalArgumentException("Either email or mobile must be provided");
//		}
//		User user = new User();
//		user.setUserName(registrationDto.getUserName());
//		user.setPassword(passwordEncoder.encode(registrationDto.getPassword()));
//
//		user.setEmailId(registrationDto.getEmailId());
//		user.setMobileNumber(registrationDto.getMobileNumber());
//
//		if (user.getEmailId() != null && userrepo.findByEmailId(user.getEmailId()) != null) {
//			throw new IllegalArgumentException("Email already in use");
//		}
//
//		if (user.getMobileNumber() != null && userrepo.findByMobileNumber(user.getMobileNumber()) != null) {
//			throw new IllegalArgumentException("Mobile number already in use");
//		}
//
//		User savedUser = userrepo.save(user);
//
//		if (savedUser.getEmailId() != null) {
//			sendRegistrationEmail(savedUser);
//		}
//
//		return savedUser;
//	}

//	@Override
//	public ImageDto editImage(ImageDto imageDto, Long userId) {
//		User user = userrepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
//
//		// Update the user's address and image fields
////	        user.setAddress(addressImageDto.getAddress());
//		user.setImage(imageDto.getImage());
//
//		userrepo.save(user);
//
//		ImageDto updatedDto = new ImageDto();
////	        updatedDto.setAddress(user.getAddress());
//		updatedDto.setImage(user.getImage());
//
//		return updatedDto;
//	}
//
//	
//
//	@Override
//	public ImageDto getImageById(ImageDto imageDto, Long userId) {
//		User user = this.userrepo.findById(userId).orElseThrow(() -> new RuntimeException("User Not Found"));
//
//		imageDto.setImage(user.getImage());
//		return imageDto;
//	}

	@Override
	public UserProfileEditDto getUserProfileById(Long userId) {
		User user = userrepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

		// Map the User entity to UserProfileDto
		UserProfileEditDto userProfileDto = new UserProfileEditDto();
		userProfileDto.setUserName(user.getUserName());
		userProfileDto.setEmailId(user.getEmailId());
		userProfileDto.setMobileNumber(user.getMobileNumber());
		userProfileDto.setImage(user.getImage());

		return userProfileDto;
	}

	@Override
	public UserProfileEditDto editProfile(UserProfileEditDto userProfileEditDto, Long userId) {
		Optional<User> users = this.userrepo.findById(userId);

		if (users.isPresent()) {
			User user = users.get();

			if (userProfileEditDto.getEmailId() != null) {
				user.setEmailId(userProfileEditDto.getEmailId());
			}
			if (userProfileEditDto.getMobileNumber() != null) {
				user.setMobileNumber(userProfileEditDto.getMobileNumber());
			}
			if (userProfileEditDto.getUserName() != null) {
				user.setUserName(userProfileEditDto.getUserName());
			}
			if (userProfileEditDto.getImage() != null) {
				user.setImage(userProfileEditDto.getImage());
			}
			User updatedUsers = userrepo.save(user);
			return convertToDto(updatedUsers);
		} else {
			throw new ResourceNotFoundException("User Is Not Found With Id: " + userId);
		}
	}

	private UserProfileEditDto convertToDto(User updatedUsers) {
		UserProfileEditDto dto = new UserProfileEditDto();

		dto.setEmailId(updatedUsers.getEmailId());
		dto.setMobileNumber(updatedUsers.getMobileNumber());
		dto.setUserName(updatedUsers.getUserName());
		dto.setImage(updatedUsers.getImage());
		return dto;
	}

	@Override
	public List<User> getAll() {
		try {
			List<User> list = this.userrepo.findAll();
			return list;
		} catch (Exception e) {
			throw new RuntimeException("Failed to fetch users", e);
		}
	}
//	@Override
//	public User addBalance(Double amount, Long userId) {
//		User user = this.userrepo.findById(userId)
//				.orElseThrow(()-> new ResourceNotFoundException("User Not Found With the UserId:" + userId));
//		user.setWalletCash(user.getWalletCash() + amount);
//		return userrepo.save(user);
//	}

//	@Override
//	@Transactional
//	public void deleteUser(Long userId) {
//		User user = this.userrepo.findById(userId)
//				.orElseThrow(() -> new ResourceNotFoundException("User Not Found With The User Id:" + userId));
//
//		addressRepo.deleteByUserId(userId);
//		cartItemsRepo.deleteByCartId(cartId); 
//		cartRepo.deleteByUserId(userId);
////		checkoutRepo.deleteByUserId(userId);
//		ordersRepo.deleteByUserId(userId);
//		favouriteRepo.deleteByUserId(userId);
//		walletRepo.deleteByUserId(userId);
//		couponRepo.deleteByUserId(userId);
//		transactionRepo.deleteByUserId(userId);
//		userrepo.delete(user);
//
//	}

	@Override
	@Transactional
	public void deleteUser(Long userId) {
		User user = this.userrepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User Not Found With The User Id: " + userId));

		// Delete addresses
		addressRepo.deleteByUserId(userId);

		// Fetch all carts for the user and delete cart items
		List<Cart> carts = cartRepo.findAllCartsByUserId(userId);
		for (Cart cart : carts) {
			cartItemsRepo.deleteByCartId(cart.getCartId());
		}

		// Now delete the carts
		cartRepo.deleteAll(carts);

		// Optional: if checkoutRepo is throwing table not found error, skip for now or
		// handle safely
		// if (checkoutRepo.existsByUserId(userId)) {
		// checkoutRepo.deleteByUserId(userId);
		// }

		// Delete all related user data
//		ordersRepo.deleteByUserId(userId);
		favouriteRepo.deleteByUserId(userId);
		walletRepo.deleteByUserId(userId);
		couponRepo.deleteByUserId(userId);
		transactionRepo.deleteByUserId(userId);

		// Finally, delete the user
		userrepo.delete(user);
	}

	@Override
	public DeliveryPartnerDto editDeliveryPartner(DeliveryPartnerDto deliveryPartnerDto, Long userId) {
		Optional<User> users = this.userrepo.findById(userId);
		if (users.isPresent()) {
			User user = users.get();
			if (deliveryPartnerDto.getAadharNumber() != null) {
				user.setAadharNumber(deliveryPartnerDto.getAadharNumber());
			}
			if (deliveryPartnerDto.getAcNumber() != null) {
				user.setAcNumber(deliveryPartnerDto.getAcNumber());
			}
			if (deliveryPartnerDto.getBankName() != null) {
				user.setBankName(deliveryPartnerDto.getBankName());
			}
			if (deliveryPartnerDto.getBranchName() != null) {
				user.setBranchName(deliveryPartnerDto.getBranchName());
			}
			if (deliveryPartnerDto.getFullName() != null) {
				user.setFullName(deliveryPartnerDto.getFullName());
			}
			if (deliveryPartnerDto.getIfscCode() != null) {
				user.setIfscCode(deliveryPartnerDto.getIfscCode());
			}
			if (deliveryPartnerDto.getLicenceNumber() != null) {
				user.setLicenceNumber(deliveryPartnerDto.getLicenceNumber());
			}
			if (deliveryPartnerDto.getPanNumber() != null) {
				user.setPanNumber(deliveryPartnerDto.getPanNumber());
			}
			if (deliveryPartnerDto.getPassbookImage() != null) {
				user.setPassbookImage(deliveryPartnerDto.getPassbookImage());
			}
			if (deliveryPartnerDto.getUanNumber() != null) {
				user.setUanNumber(deliveryPartnerDto.getUanNumber());
			}
			User updatedUser = userrepo.save(user);
			return convertToDto1(updatedUser);
		} else {
			throw new ResourceNotFoundException("User Not Found With The Id:" + userId);
		}
	}

	private DeliveryPartnerDto convertToDto1(User updatedUsers) {
		DeliveryPartnerDto dto = new DeliveryPartnerDto();

		dto.setAadharNumber(updatedUsers.getAadharNumber());
		dto.setAcNumber(updatedUsers.getAcNumber());
		dto.setBankName(updatedUsers.getBankName());
		dto.setBranchName(updatedUsers.getBranchName());
		dto.setFullName(updatedUsers.getFullName());
		dto.setIfscCode(updatedUsers.getIfscCode());
		dto.setLicenceNumber(updatedUsers.getLicenceNumber());
		dto.setPanNumber(updatedUsers.getPanNumber());
		dto.setPassbookImage(updatedUsers.getPassbookImage());
		dto.setUanNumber(updatedUsers.getUanNumber());
		return dto;
	}

	@Override
	public List<UsersGetAllDto> getUsersByRole(Role role) {
		List<User> usersList = this.userrepo.findByRole(role);
		return usersList.stream().map(this::mapToDto).collect(Collectors.toList());
	}

	private UsersGetAllDto mapToDto(User entity) {
		UsersGetAllDto dto = new UsersGetAllDto();

		dto.setEmailId(entity.getEmailId());
		dto.setMobileNumber(entity.getMobileNumber());
//		dto.setRole(entity.getRole());
		dto.setUserId(entity.getUserId());
		dto.setUserName(entity.getUserName());
		dto.setUserUserId(entity.getUserUserId());

		Long orderCount = ordersRepo.countByUserId(entity.getUserId());
		dto.setOrdersCount(orderCount);

		return dto;
	}

}
