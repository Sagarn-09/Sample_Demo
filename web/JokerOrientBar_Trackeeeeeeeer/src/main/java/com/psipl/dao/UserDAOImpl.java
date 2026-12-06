package com.psipl.dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.psipl.model.UserModel;

@Repository
public class UserDAOImpl implements UserDAO {

	@Autowired
	private SessionFactory sessionFactory;

	@Override
	public void save(UserModel user) {
		sessionFactory.getCurrentSession().saveOrUpdate(user);
	}

	@SuppressWarnings({ "unchecked", "deprecation" })
	@Override
	public List<UserModel> findAll() {
		return sessionFactory.getCurrentSession().createCriteria(UserModel.class).list();
	}

	@Override
	public UserModel findById(Integer id) {
		return (UserModel) sessionFactory.getCurrentSession().get(UserModel.class, id);
	}

	@SuppressWarnings({ "unchecked", "deprecation" })
	@Override
	public UserModel login(String userName, String password) {
		List<UserModel> users = sessionFactory.getCurrentSession().createCriteria(UserModel.class)
				.add(Restrictions.eq("userName", userName)).add(Restrictions.eq("password", password))
				.add(Restrictions.eq("active", true)).list();

		return users.isEmpty() ? null : users.get(0);
	}

	@SuppressWarnings({ "unchecked", "deprecation" })
	@Override
	public UserModel findByEmail(String userName) {
		List<UserModel> users = sessionFactory.getCurrentSession().createCriteria(UserModel.class)
				.add(Restrictions.eq("userName", userName)).list();

		return users.isEmpty() ? null : users.get(0);
	}

	@Override
	public void delete(Integer id) {
		UserModel user = findById(id);
		if (user != null) {
			sessionFactory.getCurrentSession().delete(user);
		}
	}

	@Override
	public boolean updatePassword(String userName, String newPassword) {
		UserModel user = findByEmail(userName);
		if (user != null) {
			user.setPassword(newPassword); // Update password (plain-text or encoded)
			sessionFactory.getCurrentSession().update(user);
			return true;
		}
		return false;
	}

	@Override
	public boolean verifyCurrentPassword(String userName, String currentPassword) {
		UserModel user = findByEmail(userName);
		if (user != null && user.getPassword() != null) {
			// Direct comparison for current plain text password check
			return user.getPassword().equals(currentPassword);
		}
		return false;
	}

}
