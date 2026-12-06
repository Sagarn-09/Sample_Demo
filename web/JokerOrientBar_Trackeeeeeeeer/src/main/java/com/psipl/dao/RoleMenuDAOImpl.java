package com.psipl.dao;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.psipl.model.RoleMenuModel;

@Repository
public class RoleMenuDAOImpl implements RoleMenuDAO {

	@Autowired
	private SessionFactory sessionFactory;

	@Override
	public void save(RoleMenuModel roleMenu) {
		sessionFactory.getCurrentSession().saveOrUpdate(roleMenu);
	}

	@Override
	@SuppressWarnings({ "unchecked", "deprecation" })
	public List<RoleMenuModel> findAll() {
		return sessionFactory.getCurrentSession().createCriteria(RoleMenuModel.class).list();
	}

	@Override
	public RoleMenuModel findById(Integer id) {
		return (RoleMenuModel) sessionFactory.getCurrentSession().get(RoleMenuModel.class, id);
	}

	@Override
	public void deleteById(Integer id) {
		RoleMenuModel roleMenu = findById(id);
		if (roleMenu != null) {
			sessionFactory.getCurrentSession().delete(roleMenu);
		}
	}

	@Override
	@SuppressWarnings({ "unchecked", "deprecation" })
	public List<RoleMenuModel> findParentMenus() {
		Criteria criteria = sessionFactory.getCurrentSession().createCriteria(RoleMenuModel.class);
		criteria.add(Restrictions.isNull("menuParent.id"));
		return criteria.list();
	}

	@Override
	public void deleteByRoleId(Integer roleId) {
		sessionFactory.getCurrentSession()
				.createQuery("DELETE FROM RoleMenuModel " + "WHERE menuParentID > 0 AND roleId = :roleId")
				.setParameter("roleId", roleId).executeUpdate();
	}

	@Override
	@SuppressWarnings({ "unchecked", "deprecation" })
	public List<RoleMenuModel> findMenusByRoleId(Integer roleId) {
		Criteria criteria = sessionFactory.getCurrentSession().createCriteria(RoleMenuModel.class);
		criteria.add(Restrictions.isNotNull("menuParent.id"));
		criteria.add(Restrictions.eq("roleId", roleId));
		return criteria.list();
	}

	@Override
	@SuppressWarnings({ "unchecked", "deprecation" })
	public RoleMenuModel findByMenuName(String menuName) {
		Criteria criteria = sessionFactory.getCurrentSession().createCriteria(RoleMenuModel.class);
		criteria.add(Restrictions.eq("menuName", menuName));
		List<RoleMenuModel> list = criteria.list();
		return list.isEmpty() ? null : list.get(0);
	}
}
