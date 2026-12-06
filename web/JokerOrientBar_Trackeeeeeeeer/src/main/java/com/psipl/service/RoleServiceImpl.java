package com.psipl.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psipl.dao.RoleDAO;
import com.psipl.model.RoleModel;

@Service
@Transactional
public class RoleServiceImpl implements RoleService {

	@Autowired
	private RoleDAO roleDAO;

	@Override
	public void save(RoleModel role) {
		roleDAO.save(role);
	}

	@Override
	public List<RoleModel> findAll() {
		return roleDAO.findAll();
	}

	@Override
	public RoleModel findById(Integer id) {
		return roleDAO.findById(id);
	}

	@Override
	public void deleteById(Integer id) {
		roleDAO.deleteById(id);
	}

	@Override
	public RoleModel findByRoleName(String roleName) {
		return roleDAO.findByRoleName(roleName);
	}
}
