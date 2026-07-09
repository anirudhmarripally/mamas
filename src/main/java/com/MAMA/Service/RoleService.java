package com.MAMA.Service;

import java.util.List;
import java.util.Optional;

import com.MAMA.Models.Role;

public interface RoleService {

	List<Role> getAllRoles();

	Optional<Role> getRoleById(Integer id);

	Role createRole(Role role);

	Role updateRole(Integer id, Role roleDetails);

	void deleteRole(Integer id);

}
