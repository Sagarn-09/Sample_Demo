package com.psipl.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psipl.dao.UserDAO;
import com.psipl.model.UserModel;

@Service
@Transactional
public class UserServiceImpl implements UserService {

	@Autowired
	private UserDAO userDAO;

	@Override
	public void save(UserModel user) {
		userDAO.save(user);
	}

	@Override
	public List<UserModel> findAll() {
		return userDAO.findAll();
	}

	@Override
	public UserModel findById(Integer id) {
		return userDAO.findById(id);
	}

	@Override
	public UserModel login(String userName, String password) {
		return userDAO.login(userName, password);
	}

	@Override
	public UserModel findByEmail(String userName) {
		return userDAO.findByEmail(userName);
	}

	@Override
	public void delete(Integer id) {
		userDAO.delete(id);
	}

	@Override
	public boolean updatePassword(String userName, String newPassword) {
		return userDAO.updatePassword(userName,newPassword);
	}

	@Override
	public boolean verifyCurrentPassword(String userName, String currentPassword) {
		return userDAO.verifyCurrentPassword(userName,currentPassword);
	}

}
