package com.psipl.dao;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.psipl.model.ClientMasterModel;
import com.psipl.model.POMasterModel;

@Repository
public class PoMasterDAOImpl implements PoMasterDAO {

	@Autowired
	private SessionFactory sessionFactory;

	@Override
	public void savePOMaster(POMasterModel po) {
		sessionFactory.getCurrentSession().saveOrUpdate(po);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> findPoNumbersByClientId(Long clientID) {
		String sql = "SELECT PONo FROM [dbo].[PO_Master] WHERE ClientID = :clientID ORDER BY ClientID, PONo";

		// createSQLQuery returns a list of strings since we are selecting only PONo
		return sessionFactory.getCurrentSession().createSQLQuery(sql).setParameter("clientID", clientID).list();
	}

	@Override
	public void updatePoFilesByPoNo(String poNo, String apprDesignPath, String poTenderDocPath) {
		String hql = "FROM POMasterModel WHERE poNo = :poNo";
		POMasterModel poMaster = (POMasterModel) sessionFactory.getCurrentSession().createQuery(hql)
				.setParameter("poNo", poNo).uniqueResult();

		if (poMaster != null) {
			if (apprDesignPath != null && !apprDesignPath.isEmpty()) {
				poMaster.setDocument(apprDesignPath);
			}
			if (poTenderDocPath != null && !poTenderDocPath.isEmpty()) {
				poMaster.setDocument1(poTenderDocPath);
			}
			sessionFactory.getCurrentSession().update(poMaster);
		}
	}

//	@Override
//	public void terminatePoByNo(String poNo, String terminationReason) {
//		if (poNo != null && !poNo.trim().isEmpty()) {
//			// Fetch or update the PO record in the database
//			String hql = "UPDATE POMasterModel SET isTerminated = true, terminateDate = :termDate, terminationReason = :reason WHERE poNo = :poNo";
//			sessionFactory.getCurrentSession().createQuery(hql).setParameter("termDate", new Date())
//					.setParameter("reason", terminationReason).setParameter("poNo", poNo).executeUpdate();
//		}
//	}

	

	@Override
	public BigDecimal getPoBalanceByPoNo(String poNo) {
		if (poNo == null || poNo.trim().isEmpty()) {
			return BigDecimal.ZERO;
		}

		String hql = "SELECT poBalance FROM POMasterModel WHERE poNo = :poNo";
		BigDecimal balance = (BigDecimal) sessionFactory.getCurrentSession().createQuery(hql).setParameter("poNo", poNo)
				.uniqueResult();

		return (balance != null) ? balance : BigDecimal.ZERO;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<ClientMasterModel> getExtendableClientList() {
		String sql = "SELECT DISTINCT c.* " + "FROM [dbo].[ClientMaster] c "
				+ "INNER JOIN [dbo].[PO_Master] p ON p.ClientID = c.ClientMasterAutoId " + "WHERE p.IsExtendable = 1 "
				+ "AND (p.IsDeleted = 0 OR p.IsDeleted IS NULL) " + "ORDER BY c.ClientName";
		return sessionFactory.getCurrentSession().createSQLQuery(sql).addEntity(ClientMasterModel.class).list();
	}

	@Override
	public void extendPO(Long clientID, String poNo, Integer years, Date extensionDate) {
		if (clientID == null || poNo == null || poNo.trim().isEmpty() || extensionDate == null) {
			throw new IllegalArgumentException("Invalid clientID, poNo, or extensionDate");
		}

		java.text.SimpleDateFormat sqlFmt = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.ENGLISH);
		String extDateStr = sqlFmt.format(extensionDate);

		String sql = "UPDATE [dbo].[PO_Master] " + "SET POEndDate = CONVERT(datetime, :extDate, 120), "
				+ "ActualPOEndDate = CONVERT(datetime, :extDate, 120), " + "IsExtended = 1 "
				+ "WHERE ClientID = :clientID " + "AND LTRIM(RTRIM(PONo)) = :poNo "
				+ "AND (IsDeleted = 0 OR IsDeleted IS NULL)";

		sessionFactory.getCurrentSession().createSQLQuery(sql).setParameter("extDate", extDateStr)
				.setParameter("clientID", clientID).setParameter("poNo", poNo.trim()).executeUpdate();
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> findExtendablePoNumbersByClientId(Long clientID) {
		String sql = "SELECT DISTINCT PONo FROM [dbo].[PO_Master] " + "WHERE ClientID = :clientID "
				+ "AND IsExtendable = 1 " + "AND (IsDeleted = 0 OR IsDeleted IS NULL) " + "ORDER BY PONo";
		return sessionFactory.getCurrentSession().createSQLQuery(sql).setParameter("clientID", clientID).list();
	}

	@Override
	public Date getPoEndDateByClientAndPoNo(Long clientID, String poNo) {
		if (clientID == null || poNo == null || poNo.trim().isEmpty()) {
			return null;
		}
		String sql = "SELECT TOP 1 POEndDate " + "FROM [dbo].[PO_Master] " + "WHERE ClientID = :clientID "
				+ "AND LTRIM(RTRIM(PONo)) = :poNo " + "AND IsExtendable = 1 "
				+ "AND (IsDeleted = 0 OR IsDeleted IS NULL) " + "ORDER BY AutoID DESC";
		Object result = sessionFactory.getCurrentSession().createSQLQuery(sql).setParameter("clientID", clientID)
				.setParameter("poNo", poNo.trim()).uniqueResult();

		if (result == null) {
			return null;
		}
		if (result instanceof java.util.Date) {
			return new Date(((java.util.Date) result).getTime());
		}
		String raw = result.toString().trim();
		if (raw.length() >= 10) {
			raw = raw.substring(0, 10);
		}
		try {
			java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.ENGLISH);
			sdf.setLenient(false);
			return sdf.parse(raw);
		} catch (Exception e) {
			return null;
		}
	}
	
//	@Override
//	public void terminatePoByNo(String poNo, String terminationReason) {
//		if (poNo != null && !poNo.trim().isEmpty()) {
//			String reason = (terminationReason != null) ? terminationReason.trim() : "";
//
//			java.text.SimpleDateFormat sqlFmt = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss",
//					java.util.Locale.ENGLISH);
//			String termDateStr = sqlFmt.format(new java.util.Date());
//
//			String sql = "UPDATE [dbo].[PO_Master] " + "SET IsDeleted = 1, " + "IsTerminated = 1, "
//					+ "TerminateDate = CONVERT(datetime, :termDate, 120), " + "TerminationReason = :reason "
//					+ "WHERE LTRIM(RTRIM(PONo)) = :poNo";
//
//			sessionFactory.getCurrentSession().createSQLQuery(sql).setParameter("termDate", termDateStr)
//					.setParameter("reason", reason).setParameter("poNo", poNo.trim()).executeUpdate();
//		}
//	}
	
	@Override
	public void terminatePoByNo(String poNo, String terminationReason) {
		if (poNo != null && !poNo.trim().isEmpty()) {
			String reason = (terminationReason != null) ? terminationReason.trim() : "";

			java.text.SimpleDateFormat sqlFmt = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss",
					java.util.Locale.ENGLISH);
			String termDateStr = sqlFmt.format(new java.util.Date());

			String sql = "UPDATE PO_Master " + "SET IsDeleted = 1, " + "IsTerminated = 1, "
					+ "TerminateDate = CONVERT(datetime, :termDate, 120), " + "TerminationReason = :reason "
					+ "WHERE LTRIM(RTRIM(PONo)) = :poNo";

			sessionFactory.getCurrentSession().createNativeQuery(sql).setParameter("termDate", termDateStr)
					.setParameter("reason", reason).setParameter("poNo", poNo.trim()).executeUpdate();
		}
	}

	@Override
	public List<String> findActivePoNumbersByClientId(Long clientID) {
		if (clientID == null) {
			return java.util.Collections.emptyList();
		}

		String sql = "SELECT DISTINCT LTRIM(RTRIM(PONo)) AS poNo " + "FROM PO_Master " + "WHERE ClientID = :clientID "
				+ "AND PONo IS NOT NULL AND LTRIM(RTRIM(PONo)) <> '' " + "AND (IsDeleted = 0 OR IsDeleted IS NULL) "
				+ "AND (IsTerminated = 0 OR IsTerminated IS NULL) " + "ORDER BY poNo ASC";

		@SuppressWarnings("unchecked")
		List<Object> rows = sessionFactory.getCurrentSession().createNativeQuery(sql).setParameter("clientID", clientID)
				.list();

		List<String> result = new java.util.ArrayList<>();
		for (Object row : rows) {
			if (row != null) {
				String val = String.valueOf(row).trim();
				if (!val.isEmpty()) {
					result.add(val);
				}
			}
		}
		return result;
	}

	
}
