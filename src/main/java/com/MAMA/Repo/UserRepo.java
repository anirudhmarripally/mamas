package com.MAMA.Repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.MAMA.Helper.EnumCollections.Role;
import com.MAMA.Models.User;

public interface UserRepo extends JpaRepository<User, Long> {

	User findByUserName(String userName);

	User findByMobileNumber(String mobileNumber);

	User findByEmailId(String emailId);

	User findByEmailIdOrMobileNumber(String emailId, String mobileNumber);

	User findByResetToken(String token);

	Optional<User> findById(Long id);

	List<User> findByRole(Role role);

}
