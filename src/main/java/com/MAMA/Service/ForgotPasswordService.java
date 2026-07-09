package com.MAMA.Service;

import com.MAMA.Paylods.ForgotPasswordDto;

public interface ForgotPasswordService {

	void processForgotPassword(ForgotPasswordDto forgotPasswordDto);

	void resetPassword(String token, String newPassword, String confirmPassword);

//	void resetPassword(String token, String newPassword, String confirmPassword);

//	void resetPassword(Long userId, String newPassword);
}
