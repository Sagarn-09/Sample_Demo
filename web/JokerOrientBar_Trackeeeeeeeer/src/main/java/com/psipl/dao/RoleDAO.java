package com.psipl.dao;

import com.psipl.model.RoleModel;
import java.util.List;

public interface RoleDAO {
 
	public void save(RoleModel role);

	public List<RoleModel> findAll();

	public RoleModel findById(Integer id);

	public void deleteById(Integer id);

	public RoleModel findByRoleName(String roleName);
}
