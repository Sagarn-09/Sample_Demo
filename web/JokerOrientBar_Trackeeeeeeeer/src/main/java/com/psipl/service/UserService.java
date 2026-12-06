package com.psipl.service;

import java.util.List;

import com.psipl.model.UserModel;

public interface UserService {

	public void save(UserModel user);

	public List<UserModel> findAll();

	public UserModel findById(Integer id);

	public UserModel login(String userName, String password);

	public UserModel findByEmail(String userName);

	public void delete(Integer id);

	public boolean updatePassword(String userName, String newPassword);

	public boolean verifyCurrentPassword(String userName, String currentPassword);
	
}
