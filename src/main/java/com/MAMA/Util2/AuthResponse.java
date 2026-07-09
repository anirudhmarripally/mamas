package com.MAMA.Util2;

import com.MAMA.Models.VendorEnquiry.RoleEnum;

public class AuthResponse {
    private String token;
    private Long vendorId;
    private RoleEnum role;

 

  

	public AuthResponse(String token, Long vendorId, RoleEnum role) {
		super();
		this.token = token;
		this.vendorId = vendorId;
		this.role = role;
	}



	public RoleEnum getRole() {
		return role;
	}



	public void setRole(RoleEnum role) {
		this.role = role;
	}



	public String getToken() {
        return token;
    }

    public Long getVendorId() {
        return vendorId;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
    }
    
    public AuthResponse() {
    }
}

