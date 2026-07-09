package com.MAMA.Models;

import com.MAMA.Helper.EnumCollections.ChargeType;
import com.MAMA.Helper.EnumCollections.ChargesApply;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;

//import java.math.Double;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@Entity
@Table(name = "billing_setup")
public class BillingSetup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "vendor_id", unique = true, nullable = false)
    @JsonIgnore
    private Vendor vendor;

    @Min(0) @Max(100)
    private Double serviceCharges;
    @Enumerated(EnumType.STRING)
    private ChargeType serviceChargesType;
    @Enumerated(EnumType.STRING)
    private ChargesApply serviceChargesApply;

    @Min(0) @Max(100)
    private Double discount;
    @Enumerated(EnumType.STRING)
    private ChargeType discountType;
    @Enumerated(EnumType.STRING)
    private ChargesApply discountApply;

    @Min(0) @Max(100)
    private Double deliveryCharges;
    @Enumerated(EnumType.STRING)
    private ChargeType deliveryChargesType;
    @Enumerated(EnumType.STRING)
    private ChargesApply deliveryChargesApply;

    private Double platformFeeDineIn;
    @Enumerated(EnumType.STRING)
    private ChargeType platformFeeDineInType;
    @Enumerated(EnumType.STRING)
    private ChargesApply platformFeeDineInApply;

    private Double platformFeePickUp;
    @Enumerated(EnumType.STRING)
    private ChargeType platformFeePickUpType;
    @Enumerated(EnumType.STRING)
    private ChargesApply platformFeePickUpApply;

    private Double platformFeeDelivery;
    @Enumerated(EnumType.STRING)
    private ChargeType platformFeeDeliveryType;
    @Enumerated(EnumType.STRING)
    private ChargesApply platformFeeDeliveryApply;

    @Min(0) @Max(100)
    private Double packingCharges;
    @Enumerated(EnumType.STRING)
    private ChargeType packingChargesType;
    @Enumerated(EnumType.STRING)
    private ChargesApply packingChargesApply;

    @Min(0) @Max(100)
    private Double cgst;
    @Enumerated(EnumType.STRING)
    private ChargeType cgstType;
    @Enumerated(EnumType.STRING)
    private ChargesApply cgstApply;

    @Min(0) @Max(100)
    private Double sgst;
    @Enumerated(EnumType.STRING)
    private ChargeType sgstType;
    @Enumerated(EnumType.STRING)
    private ChargesApply sgstApply;

    @Min(0) @Max(100)
    private Double commissionOnDineIn;
    @Enumerated(EnumType.STRING)
    private ChargeType commissionOnDineInType;
    @Enumerated(EnumType.STRING)
    private ChargesApply commissionOnDineInApply;

    @Min(0) @Max(100)
    private Double commissionOnDelivery;
    @Enumerated(EnumType.STRING)
    private ChargeType commissionOnDeliveryType;
    @Enumerated(EnumType.STRING)
    private ChargesApply commissionOnDeliveryApply;

    @Min(0) @Max(100)
    private Double commissionOnPickUp;
    @Enumerated(EnumType.STRING)
    private ChargeType commissionOnPickUpType;
    @Enumerated(EnumType.STRING)
    private ChargesApply commissionOnPickUpApply;
    
    
    
   
	@JsonProperty("vendorId")
	public Long getVendorId() {
		return (vendor != null) ? vendor.getVendorId() : null;	
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Vendor getVendor() {
		return vendor;
	}
	public void setVendor(Vendor vendor) {
		this.vendor = vendor;
	}
	public Double getServiceCharges() {
		return serviceCharges;
	}
	public void setServiceCharges(Double serviceCharges) {
		this.serviceCharges = serviceCharges;
	}
	public ChargeType getServiceChargesType() {
		return serviceChargesType;
	}
	public void setServiceChargesType(ChargeType serviceChargesType) {
		this.serviceChargesType = serviceChargesType;
	}
	public Double getDiscount() {
		return discount;
	}
	public void setDiscount(Double discount) {
		this.discount = discount;
	}
	public ChargeType getDiscountType() {
		return discountType;
	}
	public void setDiscountType(ChargeType discountType) {
		this.discountType = discountType;
	}
	public Double getDeliveryCharges() {
		return deliveryCharges;
	}
	public void setDeliveryCharges(Double deliveryCharges) {
		this.deliveryCharges = deliveryCharges;
	}
	public ChargeType getDeliveryChargesType() {
		return deliveryChargesType;
	}
	public void setDeliveryChargesType(ChargeType deliveryChargesType) {
		this.deliveryChargesType = deliveryChargesType;
	}
	public Double getPlatformFeeDineIn() {
		return platformFeeDineIn;
	}
	public void setPlatformFeeDineIn(Double platformFeeDineIn) {
		this.platformFeeDineIn = platformFeeDineIn;
	}
	public ChargeType getPlatformFeeDineInType() {
		return platformFeeDineInType;
	}
	public void setPlatformFeeDineInType(ChargeType platformFeeDineInType) {
		this.platformFeeDineInType = platformFeeDineInType;
	}
	public Double getPlatformFeePickUp() {
		return platformFeePickUp;
	}
	public void setPlatformFeePickUp(Double platformFeePickUp) {
		this.platformFeePickUp = platformFeePickUp;
	}
	public ChargeType getPlatformFeePickUpType() {
		return platformFeePickUpType;
	}
	public void setPlatformFeePickUpType(ChargeType platformFeePickUpType) {
		this.platformFeePickUpType = platformFeePickUpType;
	}
	public Double getPlatformFeeDelivery() {
		return platformFeeDelivery;
	}
	public void setPlatformFeeDelivery(Double platformFeeDelivery) {
		this.platformFeeDelivery = platformFeeDelivery;
	}
	public ChargeType getPlatformFeeDeliveryType() {
		return platformFeeDeliveryType;
	}
	public void setPlatformFeeDeliveryType(ChargeType platformFeeDeliveryType) {
		this.platformFeeDeliveryType = platformFeeDeliveryType;
	}
	public Double getPackingCharges() {
		return packingCharges;
	}
	public void setPackingCharges(Double packingCharges) {
		this.packingCharges = packingCharges;
	}
	public ChargeType getPackingChargesType() {
		return packingChargesType;
	}
	public void setPackingChargesType(ChargeType packingChargesType) {
		this.packingChargesType = packingChargesType;
	}
	public Double getCgst() {
		return cgst;
	}
	public void setCgst(Double cgst) {
		this.cgst = cgst;
	}
	public ChargeType getCgstType() {
		return cgstType;
	}
	public void setCgstType(ChargeType cgstType) {
		this.cgstType = cgstType;
	}
	public Double getSgst() {
		return sgst;
	}
	public void setSgst(Double sgst) {
		this.sgst = sgst;
	}
	public ChargeType getSgstType() {
		return sgstType;
	}
	public void setSgstType(ChargeType sgstType) {
		this.sgstType = sgstType;
	}
	public Double getCommissionOnDineIn() {
		return commissionOnDineIn;
	}
	public void setCommissionOnDineIn(Double commissionOnDineIn) {
		this.commissionOnDineIn = commissionOnDineIn;
	}
	public ChargeType getCommissionOnDineInType() {
		return commissionOnDineInType;
	}
	public void setCommissionOnDineInType(ChargeType commissionOnDineInType) {
		this.commissionOnDineInType = commissionOnDineInType;
	}
	public Double getCommissionOnDelivery() {
		return commissionOnDelivery;
	}
	public void setCommissionOnDelivery(Double commissionOnDelivery) {
		this.commissionOnDelivery = commissionOnDelivery;
	}
	public ChargeType getCommissionOnDeliveryType() {
		return commissionOnDeliveryType;
	}
	public void setCommissionOnDeliveryType(ChargeType commissionOnDeliveryType) {
		this.commissionOnDeliveryType = commissionOnDeliveryType;
	}
	public Double getCommissionOnPickUp() {
		return commissionOnPickUp;
	}
	public void setCommissionOnPickUp(Double commissionOnPickUp) {
		this.commissionOnPickUp = commissionOnPickUp;
	}
	public ChargeType getCommissionOnPickUpType() {
		return commissionOnPickUpType;
	}
	public void setCommissionOnPickUpType(ChargeType commissionOnPickUpType) {
		this.commissionOnPickUpType = commissionOnPickUpType;
	}
	
	public ChargesApply getServiceChargesApply() {
		return serviceChargesApply;
	}
	public void setServiceChargesApply(ChargesApply serviceChargesApply) {
		this.serviceChargesApply = serviceChargesApply;
	}
	public ChargesApply getDiscountApply() {
		return discountApply;
	}
	public void setDiscountApply(ChargesApply discountApply) {
		this.discountApply = discountApply;
	}
	public ChargesApply getDeliveryChargesApply() {
		return deliveryChargesApply;
	}
	public void setDeliveryChargesApply(ChargesApply deliveryChargesApply) {
		this.deliveryChargesApply = deliveryChargesApply;
	}
	public ChargesApply getPlatformFeeDineInApply() {
		return platformFeeDineInApply;
	}
	public void setPlatformFeeDineInApply(ChargesApply platformFeeDineInApply) {
		this.platformFeeDineInApply = platformFeeDineInApply;
	}
	public ChargesApply getPlatformFeePickUpApply() {
		return platformFeePickUpApply;
	}
	public void setPlatformFeePickUpApply(ChargesApply platformFeePickUpApply) {
		this.platformFeePickUpApply = platformFeePickUpApply;
	}
	public ChargesApply getPlatformFeeDeliveryApply() {
		return platformFeeDeliveryApply;
	}
	public void setPlatformFeeDeliveryApply(ChargesApply platformFeeDeliveryApply) {
		this.platformFeeDeliveryApply = platformFeeDeliveryApply;
	}
	public ChargesApply getPackingChargesApply() {
		return packingChargesApply;
	}
	public void setPackingChargesApply(ChargesApply packingChargesApply) {
		this.packingChargesApply = packingChargesApply;
	}
	public ChargesApply getCgstApply() {
		return cgstApply;
	}
	public void setCgstApply(ChargesApply cgstApply) {
		this.cgstApply = cgstApply;
	}
	public ChargesApply getSgstApply() {
		return sgstApply;
	}
	public void setSgstApply(ChargesApply sgstApply) {
		this.sgstApply = sgstApply;
	}
	public ChargesApply getCommissionOnDineInApply() {
		return commissionOnDineInApply;
	}
	public void setCommissionOnDineInApply(ChargesApply commissionOnDineInApply) {
		this.commissionOnDineInApply = commissionOnDineInApply;
	}
	public ChargesApply getCommissionOnDeliveryApply() {
		return commissionOnDeliveryApply;
	}
	public void setCommissionOnDeliveryApply(ChargesApply commissionOnDeliveryApply) {
		this.commissionOnDeliveryApply = commissionOnDeliveryApply;
	}
	public ChargesApply getCommissionOnPickUpApply() {
		return commissionOnPickUpApply;
	}
	public void setCommissionOnPickUpApply(ChargesApply commissionOnPickUpApply) {
		this.commissionOnPickUpApply = commissionOnPickUpApply;
	}
	public BillingSetup(Long id, Vendor vendor, @Min(0) @Max(100) Double serviceCharges, ChargeType serviceChargesType,
			ChargesApply serviceChargesApply, @Min(0) @Max(100) Double discount, ChargeType discountType,
			ChargesApply discountApply, @Min(0) @Max(100) Double deliveryCharges, ChargeType deliveryChargesType,
			ChargesApply deliveryChargesApply, Double platformFeeDineIn, ChargeType platformFeeDineInType,
			ChargesApply platformFeeDineInApply, Double platformFeePickUp, ChargeType platformFeePickUpType,
			ChargesApply platformFeePickUpApply, Double platformFeeDelivery, ChargeType platformFeeDeliveryType,
			ChargesApply platformFeeDeliveryApply, @Min(0) @Max(100) Double packingCharges,
			ChargeType packingChargesType, ChargesApply packingChargesApply, @Min(0) @Max(100) Double cgst,
			ChargeType cgstType, ChargesApply cgstApply, @Min(0) @Max(100) Double sgst, ChargeType sgstType,
			ChargesApply sgstApply, @Min(0) @Max(100) Double commissionOnDineIn, ChargeType commissionOnDineInType,
			ChargesApply commissionOnDineInApply, @Min(0) @Max(100) Double commissionOnDelivery,
			ChargeType commissionOnDeliveryType, ChargesApply commissionOnDeliveryApply,
			@Min(0) @Max(100) Double commissionOnPickUp, ChargeType commissionOnPickUpType,
			ChargesApply commissionOnPickUpApply) {
		super();
		this.id = id;
		this.vendor = vendor;
		this.serviceCharges = serviceCharges;
		this.serviceChargesType = serviceChargesType;
		this.serviceChargesApply = serviceChargesApply;
		this.discount = discount;
		this.discountType = discountType;
		this.discountApply = discountApply;
		this.deliveryCharges = deliveryCharges;
		this.deliveryChargesType = deliveryChargesType;
		this.deliveryChargesApply = deliveryChargesApply;
		this.platformFeeDineIn = platformFeeDineIn;
		this.platformFeeDineInType = platformFeeDineInType;
		this.platformFeeDineInApply = platformFeeDineInApply;
		this.platformFeePickUp = platformFeePickUp;
		this.platformFeePickUpType = platformFeePickUpType;
		this.platformFeePickUpApply = platformFeePickUpApply;
		this.platformFeeDelivery = platformFeeDelivery;
		this.platformFeeDeliveryType = platformFeeDeliveryType;
		this.platformFeeDeliveryApply = platformFeeDeliveryApply;
		this.packingCharges = packingCharges;
		this.packingChargesType = packingChargesType;
		this.packingChargesApply = packingChargesApply;
		this.cgst = cgst;
		this.cgstType = cgstType;
		this.cgstApply = cgstApply;
		this.sgst = sgst;
		this.sgstType = sgstType;
		this.sgstApply = sgstApply;
		this.commissionOnDineIn = commissionOnDineIn;
		this.commissionOnDineInType = commissionOnDineInType;
		this.commissionOnDineInApply = commissionOnDineInApply;
		this.commissionOnDelivery = commissionOnDelivery;
		this.commissionOnDeliveryType = commissionOnDeliveryType;
		this.commissionOnDeliveryApply = commissionOnDeliveryApply;
		this.commissionOnPickUp = commissionOnPickUp;
		this.commissionOnPickUpType = commissionOnPickUpType;
		this.commissionOnPickUpApply = commissionOnPickUpApply;
	}
	public BillingSetup() {
		super();
		// TODO Auto-generated constructor stub
	}
	
    
}
