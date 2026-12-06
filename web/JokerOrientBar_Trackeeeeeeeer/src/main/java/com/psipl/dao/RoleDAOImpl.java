package com.psipl.dao;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.psipl.model.RoleModel;

@Repository
public class RoleDAOImpl implements RoleDAO {

	@Autowired
	private SessionFactory sessionFactory;

	@Override
	public void save(RoleModel role) {
		sessionFactory.getCurrentSession().saveOrUpdate(role);
	}

	@Override
	@SuppressWarnings({ "unchecked", "deprecation" })
	public List<RoleModel> findAll() {
		return sessionFactory.getCurrentSession().createCriteria(RoleModel.class).list();
	}

	@Override
	public RoleModel findById(Integer id) {
		return (RoleModel) sessionFactory.getCurrentSession().get(RoleModel.class, id);
	}

	@Override
	public void deleteById(Integer id) {
		RoleModel role = findById(id);
		if (role != null) {
			sessionFactory.getCurrentSession().delete(role);
		}
	}

	@Override
	@SuppressWarnings("unchecked")
	public RoleModel findByRoleName(String roleName) {
		@SuppressWarnings("deprecation")
		Criteria criteria = sessionFactory.getCurrentSession().createCriteria(RoleModel.class)
				.add(Restrictions.eq("roleName", roleName));
		List<RoleModel> roles = criteria.list();
		return roles.isEmpty() ? null : roles.get(0);
	}
}
