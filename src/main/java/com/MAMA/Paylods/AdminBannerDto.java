package com.MAMA.Paylods;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.Lob;

public class AdminBannerDto {
    
	@Column(unique=true)
	private String companyName;
	private String establishedYear;
	private String whatsappLink;
	private String instagramLink;
	private String facebookLink;
	private String twitterLink;

	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] companyLogo;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] companyBanner;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] whatsappImage;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] instagramImage;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] facebookImage;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] twitterImage;

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getEstablishedYear() {
		return establishedYear;
	}

	public void setEstablishedYear(String establishedYear) {
		this.establishedYear = establishedYear;
	}

	public String getWhatsappLink() {
		return whatsappLink;
	}

	public void setWhatsappLink(String whatsappLink) {
		this.whatsappLink = whatsappLink;
	}

	public String getInstagramLink() {
		return instagramLink;
	}

	public void setInstagramLink(String instagramLink) {
		this.instagramLink = instagramLink;
	}

	public String getFacebookLink() {
		return facebookLink;
	}

	public void setFacebookLink(String facebookLink) {
		this.facebookLink = facebookLink;
	}

	public String getTwitterLink() {
		return twitterLink;
	}

	public void setTwitterLink(String twitterLink) {
		this.twitterLink = twitterLink;
	}

	public byte[] getCompanyLogo() {
		return companyLogo;
	}

	public void setCompanyLogo(byte[] companyLogo) {
		this.companyLogo = companyLogo;
	}

	public byte[] getCompanyBanner() {
		return companyBanner;
	}

	public void setCompanyBanner(byte[] companyBanner) {
		this.companyBanner = companyBanner;
	}

	public byte[] getWhatsappImage() {
		return whatsappImage;
	}

	public void setWhatsappImage(byte[] whatsappImage) {
		this.whatsappImage = whatsappImage;
	}

	public byte[] getInstagramImage() {
		return instagramImage;
	}

	public void setInstagramImage(byte[] instagramImage) {
		this.instagramImage = instagramImage;
	}

	public byte[] getFacebookImage() {
		return facebookImage;
	}

	public void setFacebookImage(byte[] facebookImage) {
		this.facebookImage = facebookImage;
	}

	public byte[] getTwitterImage() {
		return twitterImage;
	}

	public void setTwitterImage(byte[] twitterImage) {
		this.twitterImage = twitterImage;
	}

}
