package com.MAMA.Service;

import com.MAMA.Models.DeliveryPartnerSignUp;
import com.MAMA.Paylods.DeliveryPartnerLoginDto;
import com.MAMA.Paylods.DeliveryPartnerSignUpDto;

public interface DeliveryPartnerSignUpService {
	
	DeliveryPartnerSignUp addDeliveryPartner(DeliveryPartnerSignUpDto deliveryPartnerSignUpDto);
	
	DeliveryPartnerSignUp partnerAuthenticate(DeliveryPartnerLoginDto deliveryPartnerLoginDto);

}
