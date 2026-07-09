package com.MAMA.Paylods;

import java.util.Set;

import com.MAMA.Helper.EnumCollections.BusinessModule;
import com.MAMA.Helper.EnumCollections.EmployeeBusinessCategory;
import com.MAMA.Helper.EnumCollections.EmployeeRole;

public class EmployeeCreateDto {
    public String firstName;
    public String lastName;
    public String email;
    public String mobileNumber;
    public EmployeeRole employeeRoles;
    public EmployeeBusinessCategory businessCategory;
    public Set<BusinessModule> businessModules;
    public String username;
    public String password;
}

