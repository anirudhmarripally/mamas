package com.MAMA.Paylods;

import java.time.LocalDate;

import com.MAMA.Helper.EnumCollections.Tag;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.Lob;

public class UpcomingEventsGetDto {

	private String title;
	private String description;
	private Tag tag;
	private LocalDate launchingDate;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "LONGBLOB")
	private byte[] image;

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Tag getTag() {
		return tag;
	}

	public void setTag(Tag tag) {
		this.tag = tag;
	}

	public LocalDate getLaunchingDate() {
		return launchingDate;
	}

	public void setLaunchingDate(LocalDate launchingDate) {
		this.launchingDate = launchingDate;
	}

	public byte[] getImage() {
		return image;
	}

	public void setImage(byte[] image) {
		this.image = image;
	}

}
