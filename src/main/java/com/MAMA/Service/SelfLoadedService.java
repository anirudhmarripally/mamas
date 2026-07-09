package com.MAMA.Service;

import com.MAMA.Models.SelfLoadedEntity;
import com.MAMA.Paylods.PaymentStatusDto;

public interface SelfLoadedService {

	SelfLoadedEntity addAmount(SelfLoadedEntity selfLoadedEntity);

	PaymentStatusDto editById(PaymentStatusDto paymentStatusDto, Long selfId);

}
