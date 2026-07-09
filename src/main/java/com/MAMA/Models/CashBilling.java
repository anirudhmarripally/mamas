package com.MAMA.Models;

import com.MAMA.Helper.EnumCollections.PaymentStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "cash_billing")
public class CashBilling {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long orderId;
	private int oneRupee;
	private int twoRupee;
	private int fiveRupee;
	private int tenRupee;
	private int twentyRupee;
	private int fiftyRupee;
	private int hundredRupee;
	private int twoHundredRupee;
	private int fiveHundredRupee;
	private int twoThousandRupee;
	private Double grandTotal;
	private Double paid;
	private Double returnMoney;
	private PaymentStatus paymentStatus;
	
	public PaymentStatus getPaymentStatus() {
		return paymentStatus;
	}
	public void setPaymentStatus(PaymentStatus paymentStatus) {
		this.paymentStatus = paymentStatus;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	
	public Long getOrderId() {
		return orderId;
	}
	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}
	public int getOneRupee() {
		return oneRupee;
	}
	public void setOneRupee(int oneRupee) {
		this.oneRupee = oneRupee;
	}
	public int getTwoRupee() {
		return twoRupee;
	}
	public void setTwoRupee(int twoRupee) {
		this.twoRupee = twoRupee;
	}
	public int getFiveRupee() {
		return fiveRupee;
	}
	public void setFiveRupee(int fiveRupee) {
		this.fiveRupee = fiveRupee;
	}
	public int getTenRupee() {
		return tenRupee;
	}
	public void setTenRupee(int tenRupee) {
		this.tenRupee = tenRupee;
	}
	public int getTwentyRupee() {
		return twentyRupee;
	}
	public void setTwentyRupee(int twentyRupee) {
		this.twentyRupee = twentyRupee;
	}
	public int getFiftyRupee() {
		return fiftyRupee;
	}
	public void setFiftyRupee(int fiftyRupee) {
		this.fiftyRupee = fiftyRupee;
	}
	public int getHundredRupee() {
		return hundredRupee;
	}
	public void setHundredRupee(int hundredRupee) {
		this.hundredRupee = hundredRupee;
	}
	public int getTwoHundredRupee() {
		return twoHundredRupee;
	}
	public void setTwoHundredRupee(int twoHundredRupee) {
		this.twoHundredRupee = twoHundredRupee;
	}
	public int getFiveHundredRupee() {
		return fiveHundredRupee;
	}
	public void setFiveHundredRupee(int fiveHundredRupee) {
		this.fiveHundredRupee = fiveHundredRupee;
	}
	public int getTwoThousandRupee() {
		return twoThousandRupee;
	}
	public void setTwoThousandRupee(int twoThousandRupee) {
		this.twoThousandRupee = twoThousandRupee;
	}
	public Double getGrandTotal() {
		return grandTotal;
	}
	public void setGrandTotal(Double grandTotal) {
		this.grandTotal = grandTotal;
	}
	public Double getPaid() {
		return paid;
	}
	public void setPaid(Double paid) {
		this.paid = paid;
	}
	public Double getReturnMoney() {
		return returnMoney;
	}
	public void setReturnMoney(Double returnMoney) {
		this.returnMoney = returnMoney;
	}
	public CashBilling(Long id,Long orderId, int oneRupee, int twoRupee, int fiveRupee, int tenRupee, int twentyRupee,
			int fiftyRupee, int hundredRupee, int twoHundredRupee, int fiveHundredRupee, int twoThousandRupee,
			Double grandTotal, Double paid, Double returnMoney,PaymentStatus paymentStatus) {
		super();
		this.id = id;
		this.orderId = orderId;
		this.oneRupee = oneRupee;
		this.twoRupee = twoRupee;
		this.fiveRupee = fiveRupee;
		this.tenRupee = tenRupee;
		this.twentyRupee = twentyRupee;
		this.fiftyRupee = fiftyRupee;
		this.hundredRupee = hundredRupee;
		this.twoHundredRupee = twoHundredRupee;
		this.fiveHundredRupee = fiveHundredRupee;
		this.twoThousandRupee = twoThousandRupee;
		this.grandTotal = grandTotal;
		this.paid = paid;
		this.returnMoney = returnMoney;
		this.paymentStatus = paymentStatus; 
	}
	public CashBilling() {
		super();
		// TODO Auto-generated constructor stub
	}
}
