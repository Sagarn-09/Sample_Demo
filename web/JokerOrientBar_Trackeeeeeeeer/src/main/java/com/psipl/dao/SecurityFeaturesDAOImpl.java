package com.psipl.dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.psipl.model.SecurityFeaturesModel;

@Repository
public class SecurityFeaturesDAOImpl implements SecurityFeaturesDAO {

	@Autowired
	private SessionFactory sessionFactory;

	@Override
	@SuppressWarnings({ "unchecked", "deprecation" })
	public List<String> getSecurityFeaturesList() {
		return sessionFactory.getCurrentSession().createCriteria(SecurityFeaturesModel.class).list();
	}

}
