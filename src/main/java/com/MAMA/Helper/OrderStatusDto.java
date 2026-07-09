package com.MAMA.Helper;

import com.MAMA.Helper.EnumCollections.CashStatus;
import com.MAMA.Helper.EnumCollections.OrderStatus;

public class OrderStatusDto {
	
	private OrderStatus orderStatus;
	private CashStatus cashStatus;
	
	public CashStatus getCashStatus() {
		return cashStatus;
	}
	public void setCashStatus(CashStatus cashStatus) {
		this.cashStatus = cashStatus;
	}
	public OrderStatus getOrderStatus() {
		return orderStatus;
	}
	public void setOrderStatus(OrderStatus orderStatus) {
		this.orderStatus = orderStatus;
	}


}
