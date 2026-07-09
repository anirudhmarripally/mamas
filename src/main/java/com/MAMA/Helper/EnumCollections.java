package com.MAMA.Helper;

public class EnumCollections {
	
	
	public enum VendorCategory {
		Restaurant, FashionStore, Hotel, BanquetHall
	}

	public enum Tag {
		Veg, Non_Veg
	}
	public enum RestaurantStatus {
		Open, Close
	}
	
	public enum MenuStatus {
		Enable, Disable
	}
	

	public enum StockStatus {
		In_Stock, Out_of_Stock
	}
//	public enum PaymentStatus {
//		Pending, Successful
//	}

	public enum SeatingStatus {
		Reserved, Vacant,Occupied, Cleaning, Maintenance
	}

	public enum OrderStatus {
		PENDING, CONFIRMED, ORDER_IS_READY, WAITING_FOR_PICKUP, PROCESSING,BEING_PREPARED, COMPLETED, CANCELLED
	}

	public enum Role {
		 ROLE_USER, ROLE_ADMIN
	}

	public enum Role1 {
		ADMIN, USER
	}

	public enum Services {
		PICK_UP,
	    DINE_IN,
	    DELIVERY
	}

	public enum PlanType {
		BASIC, STANDARD, PREMIUM

	}

	public enum SubscriptionDuration {
		MONTHLY, QUARTERLY, YEARLY
	}

	public enum PaymentMethod {
		Maamaas_Wallet, Cash, Online_Payment

	}

	public enum Status {
		Active, Inactive
	}

	public enum WalletTypes {
		Company_Credited_Amount, Self_Credited_Amount, Earned_Amount, Cashbacks
	}

	public enum PartnerStatus {
		ACTIVE, INACTIVE, ON_HOLD
	}

	public enum PricingModel {
		FLAT_RATE, DISTANCE_BASED, HYBRID
	}

	public enum IdType {
		NATIONAL_ID, PASSPORT, DRIVER_LICENSE
	}

	public enum CertificationStatus {
		PENDING, VERIFIED, EXPIRED
	}

	public enum AvailabilityStatus {
		AVAILABLE, UNAVAILABLE, ON_DELIVERY
	}

	public enum VehicleType {
		BICYCLE, MOTORCYCLE, CAR, TRUCK, VAN
	}

	public enum VehicleStatus {
		ACTIVE, IN_MAINTENANCE, OUT_OF_SERVICE
	}

	public enum AssignmentStatus {
		PENDING, ASSIGNED, PICKED_UP, IN_TRANSIT, DELIVERED, FAILED, CANCELLED
	}

	public enum DocumentType {
		POD, SIGNATURE, DAMAGE_REPORT, RETURN_RECEIPT
	}

	public enum IncidentType {
		DELAY, DAMAGE, LOST, CUSTOMER_ISSUE, ACCIDENT, OTHER
	}

	public enum Severity {
		LOW, MEDIUM, HIGH, CRITICAL
	}

	public enum ResolutionStatus {
		OPEN, INVESTIGATING, RESOLVED, ESCALATED
	}

	public enum PaymentStatus {
		PENDING, PAID
	}

	public enum NotificationType {
		ASSIGNMENT, INCIDENT, PAYMENT, SYSTEM
	}

	public enum Channel {
		EMAIL, SMS, PUSH, WEBHOOK
	}

	public enum ConditionType {
		DISTANCE, WEIGHT, TIME, ITEM_COUNT
	}
	public enum EmployeeRole {
		Manager, Waiter, Chef
	}

	public enum AppliesTo {
		ALL, SPECIFIC_ZONE
	}

	public enum ApplicationStatus {
		Pending, Accepted, Rejected
	}

	public enum SubscriptionStatus {
		Active, Expired
	}

	public enum AddressCategory {
		Home, Office, Other
	}
	public enum AppType{
		Food , Fashion , BanquetHall, Room
	}
	
	public enum EmployeeBusinessCategory {
		Food, Rooms, BanquetHalls, Fashions, Groceries
	}
	public enum BusinessModule {
		Home, Company, Settings_Controls, Account_History, Order_Management, Menu_Management, Inventory_Management, Chef_Management, Payment_Transactions, Table_Management, Delivery_Management, Promotions_Discounts, Report_Analysis	}
	public enum ERole {
	    ROLE_USER,
	    ROLE_ADMIN,
	    ROLE_EMPLOYEE
	}
	public enum ChargeType {
	    CUSTOMER_PAYABLE,
	    BUSINESS_BORNE
	}
	public enum CashStatus {
		PENDING,ACCEPT, DECLINE
	}

	public enum ChargesApply {
		Applicable, Not_Applicable
	}
	
}
