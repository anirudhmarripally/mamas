package com.MAMA.Paylods;

import com.MAMA.Helper.EnumCollections.PaymentStatus;

public class PaymentStatusDto {

	private PaymentStatus paymentStatus = PaymentStatus.PENDING;

	public PaymentStatus getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(PaymentStatus paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

}
