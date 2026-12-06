package com.psipl.dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.psipl.model.ClientMasterModel;
import com.psipl.model.RoleMenuModel;

@Repository
public class ClientDAOImpl implements ClientDAO {

	@Autowired
	private SessionFactory sessionFactory;

//	@Override
//	@SuppressWarnings({ "unchecked", "deprecation" })
//	public List<ClientMasterModel> getClientList() {
//		return sessionFactory.getCurrentSession().createCriteria(ClientMasterModel.class)
//				.addOrder(Order.asc("clientName"))
//				.list();
//	}

	@Override
	public void save(ClientMasterModel clientModel) {
		sessionFactory.getCurrentSession().saveOrUpdate(clientModel);
	}

	@Override
	@SuppressWarnings({ "unchecked", "deprecation" })
	public List<ClientMasterModel> getClientList() {
		String hql = "FROM ClientMasterModel c ORDER BY "
				+ "CASE WHEN c.clientName = 'ADD NEW' OR c.clientName = '+ Add New Client' THEN 0 ELSE 1 END, "
				+ "c.clientName ASC";

		return sessionFactory.getCurrentSession().createQuery(hql, ClientMasterModel.class).list();
	}

	@Override
	@SuppressWarnings({ "unchecked" })
	public List<ClientMasterModel> getClientsWithPendingPo() {
		String sql = "SELECT DISTINCT CM.ClientMasterAutoId, CM.ClientName " + "FROM ClientMaster CM "
				+ "JOIN PO_Master PM ON CM.ClientMasterAutoId = PM.ClientID " + "WHERE PM.POEntryDate IS NULL "
				+ "ORDER BY CM.ClientName ASC";

		return sessionFactory.getCurrentSession().createNativeQuery(sql, ClientMasterModel.class).list();
	}

//	@Override
//	public List<ClientMasterModel> getClientsWithActivePOs() {
//		String sql = "SELECT DISTINCT CM.ClientMasterAutoId, CM.ClientName " + "FROM ClientMaster CM "
//				+ "JOIN PO_Master PM ON CM.ClientMasterAutoId = PM.ClientID "
//				+ "WHERE PM.IsDeleted = 0 AND (PM.IsTerminated = 0 OR PM.IsTerminated IS NULL) "
//				+ "ORDER BY CM.ClientName ASC";
//
//		return sessionFactory.getCurrentSession().createNativeQuery(sql, ClientMasterModel.class).list();
//	}

	@Override
	public List<ClientMasterModel> getClientsWithActivePOs() {
		String sql = "SELECT DISTINCT CM.ClientMasterAutoId AS clientMasterAutoId, CM.ClientName AS clientName "
				+ "FROM ClientMaster CM " + "INNER JOIN PO_Master PM ON CM.ClientMasterAutoId = PM.ClientID "
				+ "WHERE (PM.IsDeleted = 0 OR PM.IsDeleted IS NULL) "
				+ "AND (PM.IsTerminated = 0 OR PM.IsTerminated IS NULL) " + "ORDER BY CM.ClientName ASC";

		@SuppressWarnings("unchecked")
		List<ClientMasterModel> list = sessionFactory.getCurrentSession().createNativeQuery(sql)
				.addScalar("clientMasterAutoId", org.hibernate.type.IntegerType.INSTANCE)
				.addScalar("clientName", org.hibernate.type.StringType.INSTANCE)
				.setResultTransformer(org.hibernate.transform.Transformers.aliasToBean(ClientMasterModel.class)).list();

		return list;
	}
	
// Design Approval Pending Client List new queery given by lahu sir	
//	SELECT DISTINCT CM.ClientMasterAutoId, CM.ClientName FROM ClientMaster CM 
//	JOIN PO_Master PM ON CM.ClientMasterAutoId = PM.ClientID 
//	WHERE PM.Document IS NULL OR (PM.Document1 IS NULL AND PM.Document2 IS NULL AND PM.Document3 IS NULL AND PM.Document4 IS NULL)
//	ORDER BY CM.ClientName ASC

}
