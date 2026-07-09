package com.MAMA.Models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.MAMA.Helper.EnumCollections.AppType;
import com.MAMA.Helper.EnumCollections.VendorCategory;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Vendor {

	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long vendorId;

//    @OneToOne
//    @JoinColumn(name = "user_id", unique = true, nullable = false)
//    @JsonIgnore
//    private User user;

	private String location;
	@Column(unique = true)
	private String doorNumber;
	private String addressLine;
	private String landMark;
	private String city;
	private String state;
	private Integer pincode;
	
	private VendorCategory vendorType;

	@OneToOne(mappedBy = "vendor", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
	private AdminAboutUs aboutUs;

	@OneToMany(mappedBy = "vendor", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
	private List<Dish> dishes = new ArrayList<>();

	@OneToOne(mappedBy = "vendor", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	@JsonIgnore
	private AdminBannerEntity adminBannerEntity;
	
	@OneToOne(mappedBy = "vendor", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	@JsonIgnore
	private BillingSetup billingSetup;
	

	@JsonProperty("companyLogo")
	public byte[] getCompanyLogo() {
		return (adminBannerEntity != null) ? adminBannerEntity.getCompanyLogo() : null;	
	}

	public AdminBannerEntity getAdminBannerEntity() {
		return adminBannerEntity;
	}

	public void setAdminBannerEntity(AdminBannerEntity adminBannerEntity) {
		this.adminBannerEntity = adminBannerEntity;
	}

	public BillingSetup getBillingSetup() {
		return billingSetup;
	}

	public void setBillingSetup(BillingSetup billingSetup) {
		this.billingSetup = billingSetup;
	}

	public List<Dish> getDishes() {
		return dishes;
	}

	public void setDishes(List<Dish> dishes) {
		this.dishes = dishes;
	}

	public AdminAboutUs getAboutUs() {
		return aboutUs;
	}

	public void setAboutUs(AdminAboutUs aboutUs) {
		this.aboutUs = aboutUs;
	}

	public VendorCategory getVendorType() {
		return vendorType;
	}

	public void setVendorType(VendorCategory vendorType) {
		this.vendorType = vendorType;
	}

	private String registeredName;
	private boolean registeredNameStatus;

	private String businessPlan;
	private boolean businessPlanStatus;

	private String type;
	private boolean typeStatus;

	private String ownerName;
	private boolean ownerNameStatus;
    
	@Column(unique = true)
	private String mobileNumber;
	private boolean mobileNumberStatus;

	private String email;
	private boolean emailStatus;

	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] aadharPhotoFront;
	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] aadharPhotoBack;
	private String aadharNumber;
	private Boolean aadharNumberStatus = false;

	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] panCard;
	private String panCardNumber;
	private boolean panCardStatus = false;

	private String websiteName;
	private boolean websiteNameStatus;

	private String gstNumber;
	private boolean gstNumberStatus;

	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] registeredDocumentsFront;
	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] registeredDocumentsBack;
	private boolean registeredDocumentsStatus;

	// Trade License
	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] tradeLicense;
	private boolean tradeLicenseStatus;
	private LocalDate tradeLicenseStartDate;
	private LocalDate tradeLicenseEndDate;

	// FSSAI License
	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] fssaiLicense;
	private boolean fssaiLicenseStatus;
	private LocalDate fssaiStartDate;
	private LocalDate fssaiEndDate;

	// Labour License
	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] labourLicense;
	private boolean labourLicenseStatus;
	private LocalDate labourStartDate;
	private LocalDate labourEndDate;

	private String remarks;

	private String holderName;
	private String accountNumber;
	private String branchName;
	private String ifscCode;

	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] passbook;

	@Enumerated
	private AppType businessVertical;
	@Column(unique = true)
	private String userName;
	private String password;

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}



	public AppType getBusinessVertical() {
		return businessVertical;
	}

	public void setBusinessVertical(AppType businessVertical) {
		this.businessVertical = businessVertical;
	}

	public String getHolderName() {
		return holderName;
	}

	public void setHolderName(String holderName) {
		this.holderName = holderName;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public byte[] getPassbook() {
		return passbook;
	}

	public void setPassbook(byte[] passbook) {
		this.passbook = passbook;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getDoorNumber() {
		return doorNumber;
	}

	public void setDoorNumber(String doorNumber) {
		this.doorNumber = doorNumber;
	}

	public String getAddressLine() {
		return addressLine;
	}

	public void setAddressLine(String addressLine) {
		this.addressLine = addressLine;
	}

	public String getLandMark() {
		return landMark;
	}

	public void setLandMark(String landMark) {
		this.landMark = landMark;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public Integer getPincode() {
		return pincode;
	}

	public void setPincode(Integer pincode) {
		this.pincode = pincode;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public boolean isRegisteredNameStatus() {
		return registeredNameStatus;
	}

	public void setRegisteredNameStatus(boolean registeredNameStatus) {
		this.registeredNameStatus = registeredNameStatus;
	}

	public boolean isBusinessPlanStatus() {
		return businessPlanStatus;
	}

	public void setBusinessPlanStatus(boolean businessPlanStatus) {
		this.businessPlanStatus = businessPlanStatus;
	}

	public boolean isTypeStatus() {
		return typeStatus;
	}

	public void setTypeStatus(boolean typeStatus) {
		this.typeStatus = typeStatus;
	}

	public boolean isOwnerNameStatus() {
		return ownerNameStatus;
	}

	public void setOwnerNameStatus(boolean ownerNameStatus) {
		this.ownerNameStatus = ownerNameStatus;
	}

	public boolean isMobileNumberStatus() {
		return mobileNumberStatus;
	}

	public void setMobileNumberStatus(boolean mobileNumberStatus) {
		this.mobileNumberStatus = mobileNumberStatus;
	}

	public boolean isEmailStatus() {
		return emailStatus;
	}

	public void setEmailStatus(boolean emailStatus) {
		this.emailStatus = emailStatus;
	}

	public byte[] getAadharPhotoFront() {
		return aadharPhotoFront;
	}

	public void setAadharPhotoFront(byte[] aadharPhotoFront) {
		this.aadharPhotoFront = aadharPhotoFront;
	}

	public byte[] getAadharPhotoBack() {
		return aadharPhotoBack;
	}

	public void setAadharPhotoBack(byte[] aadharPhotoBack) {
		this.aadharPhotoBack = aadharPhotoBack;
	}

	public Boolean getAadharNumberStatus() {
		return aadharNumberStatus;
	}

	public void setAadharNumberStatus(Boolean aadharNumberStatus) {
		this.aadharNumberStatus = aadharNumberStatus;
	}

	public boolean isWebsiteNameStatus() {
		return websiteNameStatus;
	}

	public void setWebsiteNameStatus(boolean websiteNameStatus) {
		this.websiteNameStatus = websiteNameStatus;
	}

	// Constructors, Getters, Setters

	public Long getVendorId() {
		return vendorId;
	}

	public void setVendorId(Long vendorId) {
		this.vendorId = vendorId;
	}

	public String getRegisteredName() {
		return registeredName;
	}

	public void setRegisteredName(String registeredName) {
		this.registeredName = registeredName;
	}

	public String getBusinessPlan() {
		return businessPlan;
	}

	public void setBusinessPlan(String businessPlan) {
		this.businessPlan = businessPlan;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAadharNumber() {
		return aadharNumber;
	}

	public void setAadharNumber(String aadharNumber) {
		this.aadharNumber = aadharNumber;
	}

	public boolean isAadharNumberStatus() {
		return aadharNumberStatus;
	}

	public void setAadharNumberStatus(boolean aadharNumberStatus) {
		this.aadharNumberStatus = aadharNumberStatus;
	}

	public byte[] getPanCard() {
		return panCard;
	}

	public void setPanCard(byte[] panCard) {
		this.panCard = panCard;
	}

	public String getPanCardNumber() {
		return panCardNumber;
	}

	public void setPanCardNumber(String panCardNumber) {
		this.panCardNumber = panCardNumber;
	}

	public boolean isPanCardStatus() {
		return panCardStatus;
	}

	public void setPanCardStatus(boolean panCardStatus) {
		this.panCardStatus = panCardStatus;
	}

	public String getWebsiteName() {
		return websiteName;
	}

	public void setWebsiteName(String websiteName) {
		this.websiteName = websiteName;
	}

	public String getGstNumber() {
		return gstNumber;
	}

	public void setGstNumber(String gstNumber) {
		this.gstNumber = gstNumber;
	}

	public boolean isGstNumberStatus() {
		return gstNumberStatus;
	}

	public void setGstNumberStatus(boolean gstNumberStatus) {
		this.gstNumberStatus = gstNumberStatus;
	}

	public byte[] getRegisteredDocumentsFront() {
		return registeredDocumentsFront;
	}

	public void setRegisteredDocumentsFront(byte[] registeredDocumentsFront) {
		this.registeredDocumentsFront = registeredDocumentsFront;
	}

	public byte[] getRegisteredDocumentsBack() {
		return registeredDocumentsBack;
	}

	public void setRegisteredDocumentsBack(byte[] registeredDocumentsBack) {
		this.registeredDocumentsBack = registeredDocumentsBack;
	}

	public boolean isRegisteredDocumentsStatus() {
		return registeredDocumentsStatus;
	}

	public void setRegisteredDocumentsStatus(boolean registeredDocumentsStatus) {
		this.registeredDocumentsStatus = registeredDocumentsStatus;
	}

	public byte[] getTradeLicense() {
		return tradeLicense;
	}

	public void setTradeLicense(byte[] tradeLicense) {
		this.tradeLicense = tradeLicense;
	}

	public boolean isTradeLicenseStatus() {
		return tradeLicenseStatus;
	}

	public void setTradeLicenseStatus(boolean tradeLicenseStatus) {
		this.tradeLicenseStatus = false;
	}

	public LocalDate getTradeLicenseStartDate() {
		return tradeLicenseStartDate;
	}

	public void setTradeLicenseStartDate(LocalDate tradeLicenseStartDate) {
		this.tradeLicenseStartDate = tradeLicenseStartDate;
	}

	public LocalDate getTradeLicenseEndDate() {
		return tradeLicenseEndDate;
	}

	public void setTradeLicenseEndDate(LocalDate tradeLicenseEndDate) {
		this.tradeLicenseEndDate = tradeLicenseEndDate;
	}

	public byte[] getFssaiLicense() {
		return fssaiLicense;
	}

	public void setFssaiLicense(byte[] fssaiLicense) {
		this.fssaiLicense = fssaiLicense;
	}

	public boolean isFssaiLicenseStatus() {
		return fssaiLicenseStatus;
	}

	public void setFssaiLicenseStatus(boolean fssaiLicenseStatus) {
		this.fssaiLicenseStatus = fssaiLicenseStatus;
	}

	public LocalDate getFssaiStartDate() {
		return fssaiStartDate;
	}

	public void setFssaiStartDate(LocalDate fssaiStartDate) {
		this.fssaiStartDate = fssaiStartDate;
	}

	public LocalDate getFssaiEndDate() {
		return fssaiEndDate;
	}

	public void setFssaiEndDate(LocalDate fssaiEndDate) {
		this.fssaiEndDate = fssaiEndDate;
	}

	public byte[] getLabourLicense() {
		return labourLicense;
	}

	public void setLabourLicense(byte[] labourLicense) {
		this.labourLicense = labourLicense;
	}

	public boolean isLabourLicenseStatus() {
		return labourLicenseStatus;
	}

	public void setLabourLicenseStatus(boolean labourLicenseStatus) {
		this.labourLicenseStatus = labourLicenseStatus;
	}

	public LocalDate getLabourStartDate() {
		return labourStartDate;
	}

	public void setLabourStartDate(LocalDate labourStartDate) {
		this.labourStartDate = labourStartDate;
	}

	public LocalDate getLabourEndDate() {
		return labourEndDate;
	}

	public void setLabourEndDate(LocalDate labourEndDate) {
		this.labourEndDate = labourEndDate;
	}

//	public User getUser() {
//		return user;
//	}
//
//	public void setUser(User user) {
//		this.user = user;
//	}

	public Vendor() {
		this.panCardStatus = false;
		this.gstNumberStatus = false;
		this.registeredDocumentsStatus = false;
		this.tradeLicenseStatus = false;
		this.fssaiLicenseStatus = false;
		this.labourLicenseStatus = false;
		this.aadharNumberStatus = false;
	}

	public Vendor(Long vendorId, String location, String doorNumber, String addressLine, String landMark, String city,
			String state, Integer pincode, VendorCategory vendorType, AdminAboutUs aboutUs,
			List<Dish> dishes, AdminBannerEntity adminBannerEntity, String registeredName,
			boolean registeredNameStatus, String businessPlan, boolean businessPlanStatus, String type,
			boolean typeStatus, String ownerName, boolean ownerNameStatus, String mobileNumber,
			boolean mobileNumberStatus, String email, boolean emailStatus, byte[] aadharPhotoFront,
			byte[] aadharPhotoBack, String aadharNumber, Boolean aadharNumberStatus, byte[] panCard,
			String panCardNumber, boolean panCardStatus, String websiteName, boolean websiteNameStatus,
			String gstNumber, boolean gstNumberStatus, byte[] registeredDocumentsFront, byte[] registeredDocumentsBack,
			boolean registeredDocumentsStatus, byte[] tradeLicense, boolean tradeLicenseStatus,
			LocalDate tradeLicenseStartDate, LocalDate tradeLicenseEndDate, byte[] fssaiLicense,
			boolean fssaiLicenseStatus, LocalDate fssaiStartDate, LocalDate fssaiEndDate, byte[] labourLicense,
			boolean labourLicenseStatus, LocalDate labourStartDate, LocalDate labourEndDate, String remarks,
			String holderName, String accountNumber, String branchName, String ifscCode, byte[] passbook,
			AppType businessVertical, String userName, String password,BillingSetup billingSetup) {
		super();
		this.vendorId = vendorId;
		this.location = location;
		this.doorNumber = doorNumber;
		this.addressLine = addressLine;
		this.landMark = landMark;
		this.city = city;
		this.state = state;
		this.pincode = pincode;
		this.vendorType = vendorType;
		this.aboutUs = aboutUs;
		this.dishes = dishes;
		this.adminBannerEntity = adminBannerEntity;
		this.billingSetup = billingSetup;
		this.registeredName = registeredName;
		this.registeredNameStatus = registeredNameStatus;
		this.businessPlan = businessPlan;
		this.businessPlanStatus = businessPlanStatus;
		this.type = type;
		this.typeStatus = typeStatus;
		this.ownerName = ownerName;
		this.ownerNameStatus = ownerNameStatus;
		this.mobileNumber = mobileNumber;
		this.mobileNumberStatus = mobileNumberStatus;
		this.email = email;
		this.emailStatus = emailStatus;
		this.aadharPhotoFront = aadharPhotoFront;
		this.aadharPhotoBack = aadharPhotoBack;
		this.aadharNumber = aadharNumber;
		this.aadharNumberStatus = aadharNumberStatus;
		this.panCard = panCard;
		this.panCardNumber = panCardNumber;
		this.panCardStatus = panCardStatus;
		this.websiteName = websiteName;
		this.websiteNameStatus = websiteNameStatus;
		this.gstNumber = gstNumber;
		this.gstNumberStatus = gstNumberStatus;
		this.registeredDocumentsFront = registeredDocumentsFront;
		this.registeredDocumentsBack = registeredDocumentsBack;
		this.registeredDocumentsStatus = registeredDocumentsStatus;
		this.tradeLicense = tradeLicense;
		this.tradeLicenseStatus = tradeLicenseStatus;
		this.tradeLicenseStartDate = tradeLicenseStartDate;
		this.tradeLicenseEndDate = tradeLicenseEndDate;
		this.fssaiLicense = fssaiLicense;
		this.fssaiLicenseStatus = fssaiLicenseStatus;
		this.fssaiStartDate = fssaiStartDate;
		this.fssaiEndDate = fssaiEndDate;
		this.labourLicense = labourLicense;
		this.labourLicenseStatus = labourLicenseStatus;
		this.labourStartDate = labourStartDate;
		this.labourEndDate = labourEndDate;
		this.remarks = remarks;
		this.holderName = holderName;
		this.accountNumber = accountNumber;
		this.branchName = branchName;
		this.ifscCode = ifscCode;
		this.passbook = passbook;
		this.businessVertical = businessVertical;
		this.userName = userName;
		this.password = password;
	}

	
}
