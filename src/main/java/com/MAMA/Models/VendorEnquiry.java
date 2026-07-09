package com.MAMA.Models;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.MAMA.Helper.EnumCollections.AppType;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "vendor_enquiry")
public class VendorEnquiry implements UserDetails{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long vendorId;
	
	private String name;
	@Column(unique = true)
	private String email;
	private String mobileNumber;
	private String city;
	private AppType  businessVertical;
	private Long parentId;
	
	private String username;
	private String password;
	private boolean enabled;
	 @Enumerated(EnumType.STRING)
	    private RoleEnum role;  // VENDOR or EMPLOYEE

	    public enum RoleEnum {
	        VENDOR,
	        EMPLOYEE
	    }
	
	@OneToMany(mappedBy = "vendorEnquiry", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JsonIgnore 
	private List<Payment> payments;
	

	    // UserDetails methods
	    @OneToOne(mappedBy = "vendorEnquiry", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	    @JsonIgnore
	    private VendorSubscription vendorSubscription;

//	    @ManyToMany(fetch = FetchType.EAGER)
//	    @JoinTable(
//	        name = "user_roles",
//	        joinColumns = @JoinColumn(name = "user_id"),
//	        inverseJoinColumns = @JoinColumn(name = "role_id")
//	    )
//	    private Set<Role> roles = new HashSet<>();

	    
	    @Override
	    @JsonIgnore
	    public Collection<? extends GrantedAuthority> getAuthorities() {
	        return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role.name()));
	    }
	    @Override
	    public boolean isAccountNonExpired() { return true; }

	    @Override
	    public boolean isAccountNonLocked() { return true; }

	    @Override
	    public boolean isCredentialsNonExpired() { return true; }
	    
	    
	
	public RoleEnum getRole() {
			return role;
		}
		public void setRole(RoleEnum role) {
			this.role = role;
		}
	public Long getVendorId() {
			return vendorId;
		}
		public void setVendorId(Long vendorId) {
			this.vendorId = vendorId;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getMobileNumber() {
			return mobileNumber;
		}
		public void setMobileNumber(String mobileNumber) {
			this.mobileNumber = mobileNumber;
		}
		public String getCity() {
			return city;
		}
		public void setCity(String city) {
			this.city = city;
		}
		public AppType getBusinessVertical() {
			return businessVertical;
		}
		public void setBusinessVertical(AppType businessVertical) {
			this.businessVertical = businessVertical;
		}
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		public boolean isEnabled() {
			return enabled;
		}
		public void setEnabled(boolean enabled) {
			this.enabled = enabled;
		}
		public List<Payment> getPayments() {
			return payments;
		}
		public void setPayments(List<Payment> payments) {
			this.payments = payments;
		}
		public VendorSubscription getVendorSubscription() {
			return vendorSubscription;
		}
		public void setVendorSubscription(VendorSubscription vendorSubscription) {
			this.vendorSubscription = vendorSubscription;
		}
//		public Set<Role> getRoles() {
//			return roles;
//		}
//		public void setRoles(Set<Role> roles) {
//			this.roles = roles;
//		}
		
	
	
	public Long getParentId() {
			return parentId;
		}
		public void setParentId(Long parentId) {
			this.parentId = parentId;
		}
	public VendorEnquiry(Long vendorId,Long parentId, String name, String email, String mobileNumber, String city,
				AppType businessVertical, String username, String password, boolean enabled, List<Payment> payments,
				 VendorSubscription vendorSubscription) {
			super();
			this.vendorId = vendorId;
			this.name = name;
			this.email = email;
			this.mobileNumber = mobileNumber;
			this.city = city;
			this.businessVertical = businessVertical;
			this.username = username;
			this.password = password;
			this.enabled = enabled;
			this.payments = payments;
			this.vendorSubscription = vendorSubscription;
			
			this.parentId = parentId;
		}
	public VendorEnquiry() {
		super();
	}

	

}
