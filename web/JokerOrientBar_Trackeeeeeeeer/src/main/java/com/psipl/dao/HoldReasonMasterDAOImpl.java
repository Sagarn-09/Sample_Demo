package com.psipl.dao;

import java.util.Collections;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.psipl.model.HoldReasonMasterModel;

@Repository
public class HoldReasonMasterDAOImpl implements HoldReasonMasterDAO {

	@Autowired
	private SessionFactory sessionFactory;

	@Override
	public List<HoldReasonMasterModel> getActiveHoldReasons() {
		try {
			Session session = sessionFactory.getCurrentSession();
			return session.createQuery(
					"FROM HoldReasonMasterModel h WHERE (h.isDeleted = false OR h.isDeleted IS NULL) ORDER BY h.holdReason ASC",
					HoldReasonMasterModel.class).getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			return Collections.emptyList();
		}
	}
}
