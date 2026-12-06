package com.psipl.service;

import com.psipl.model.RoleModel;
import java.util.List;

public interface RoleService {

	public void save(RoleModel role);

	public List<RoleModel> findAll();

	public RoleModel findById(Integer id);

	public void deleteById(Integer id);

	public RoleModel findByRoleName(String roleName);
}
