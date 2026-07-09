package com.MAMA.Service;

import com.MAMA.Models.User;
import com.MAMA.Paylods.UserLoginDto;

public interface UserLoginService {

	User authenticate(UserLoginDto userLoginDto);

}
