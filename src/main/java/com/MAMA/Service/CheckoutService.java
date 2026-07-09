package com.MAMA.Service;

import com.MAMA.Paylods.CartCheckOutListDto;

public interface CheckoutService {

	CartCheckOutListDto saveDto(CartCheckOutListDto cartCheckOutListDto, Long userId);

	CartCheckOutListDto getCheckoutById(Long id);

}
