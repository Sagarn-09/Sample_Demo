package com.psipl.dao;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.hibernate.Criteria;
import org.hibernate.SQLQuery;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.psipl.model.CapacityMasterModel;

@Repository
public class CapacityMasterDAOImpl implements CapacityMasterDAO {

	@Autowired
	private SessionFactory sessionFactory;
	private static final String DISTINCT_PROCESSES_SQL = "SELECT DISTINCT ProcessName FROM [dbo].[CapacityMaster] "
			+ "WHERE ProcessName IS NOT NULL AND LTRIM(RTRIM(ProcessName)) <> '' "
			+ "AND (IsDeleted = 0 OR IsDeleted IS NULL) "
			+ "ORDER BY ProcessName";

	private static final String LAST_SCHEDULE_DATE_BY_PROCESS_SQL = "SELECT MAX(ScheduleDate) FROM ("
			+ "  SELECT FromDate AS ScheduleDate FROM [dbo].[CapacityMaster] "
			+ "  WHERE REPLACE(LTRIM(RTRIM(ProcessName)), ' ', '') = REPLACE(LTRIM(RTRIM(:processName)), ' ', '') "
			+ "  AND FromDate IS NOT NULL AND (IsDeleted = 0 OR IsDeleted IS NULL) "
			+ "  UNION ALL "
			+ "  SELECT ToDate AS ScheduleDate FROM [dbo].[CapacityMaster] "
			+ "  WHERE REPLACE(LTRIM(RTRIM(ProcessName)), ' ', '') = REPLACE(LTRIM(RTRIM(:processName)), ' ', '') "
			+ "  AND ToDate IS NOT NULL AND (IsDeleted = 0 OR IsDeleted IS NULL)"
			+ ") AS ProcessDates";

	@Override
	public List<String> findDistinctProcessNames() {
		List<String> processNames = new ArrayList<String>();
		processNames.add("Digital Printing B/W");
		processNames.add("Digital Printing Color");
		return processNames;
	}
	
	@Override
	@SuppressWarnings({ "unchecked", "deprecation" })
	public List<CapacityMasterModel> findCapacityMasterList(String processName) {
		Criteria criteria = sessionFactory.getCurrentSession().createCriteria(CapacityMasterModel.class);
		criteria.add(Restrictions.or(Restrictions.eq("isDeleted", Boolean.FALSE), Restrictions.isNull("isDeleted")));

		if (processName != null && !processName.trim().isEmpty()) {
			criteria.add(Restrictions.eq("processName", processName.trim()));
		}

		criteria.addOrder(Order.desc("fromDate"));
		criteria.addOrder(Order.desc("capacityMasterAutoId"));
		return criteria.list();
	}

	@Override
	public Date findLastJobScheduleDate(String processName) {
		if (processName == null || processName.trim().isEmpty()) {
			return null;
		}
		SQLQuery query = sessionFactory.getCurrentSession().createSQLQuery(LAST_SCHEDULE_DATE_BY_PROCESS_SQL);
		query.setParameter("processName", processName.trim());
		Object result = query.uniqueResult();
		Date parsed = toDate(result);
		if (parsed != null) {
			return parsed;
		}
		if (result != null) {
			try {
				String str = result.toString().trim();
				if (str.length() >= 10) {
					return new SimpleDateFormat("dd-MMM-yyyy").parse(str.substring(0, 10));
				}
			} catch (Exception ignored) {
				// fallback if unparseable
			}
		}
		return null;
	}

	@Override
	@SuppressWarnings("deprecation")
	public CapacityMasterModel findById(BigDecimal id) {
		if (id == null) {
			return null;
		}
		Criteria criteria = sessionFactory.getCurrentSession().createCriteria(CapacityMasterModel.class);
		criteria.add(Restrictions.eq("capacityMasterAutoId", id));
		return (CapacityMasterModel) criteria.uniqueResult();
	}

	@Override
	public void saveOrUpdate(CapacityMasterModel model) {
		if (model == null) {
			return;
		}
		sessionFactory.getCurrentSession().saveOrUpdate(model);
	}

	private Date toDate(Object value) {
		if (value == null) {
			return null;
		}
		if (value instanceof Date) {
			return (Date) value;
		}
		if (value instanceof java.sql.Timestamp) {
			return new Date(((java.sql.Timestamp) value).getTime());
		}
		if (value instanceof java.sql.Date) {
			return new Date(((java.sql.Date) value).getTime());
		}
		return null;
	}

	private static final String FUSING_LAMINATION_PROCESS = "Fusing / Lamination";

	@Override
	@SuppressWarnings({ "unchecked", "deprecation" })
	public List<CapacityMasterModel> findFusingLaminationList() {
		Criteria criteria = sessionFactory.getCurrentSession().createCriteria(CapacityMasterModel.class);
		criteria.add(Restrictions.or(Restrictions.eq("isDeleted", Boolean.FALSE), Restrictions.isNull("isDeleted")));
		criteria.add(Restrictions.eq("processName", FUSING_LAMINATION_PROCESS));
		criteria.addOrder(Order.desc("fromDate"));
		criteria.addOrder(Order.desc("capacityMasterAutoId"));
		return criteria.list();
	}

	@Override
	public Date findLastFusingLaminationScheduleDate() {
		SQLQuery query = sessionFactory.getCurrentSession().createSQLQuery(LAST_SCHEDULE_DATE_BY_PROCESS_SQL);
		query.setParameter("processName", FUSING_LAMINATION_PROCESS);
		Object result = query.uniqueResult();
		Date parsed = toDate(result);
		if (parsed != null) {
			return parsed;
		}
		if (result != null) {
			try {
				String str = result.toString().trim();
				if (str.length() >= 10) {
					return new SimpleDateFormat("dd-MMM-yyyy").parse(str.substring(0, 10));
				}
			} catch (Exception ignored) {
				// fallback if unparseable
			}
		}
		return null;
	}

	private static final String PVC_CARD_CUTTING_PROCESS = "PVC Card Cutting";

	@Override
	@SuppressWarnings({ "unchecked", "deprecation" })
	public List<CapacityMasterModel> findPvcCardCuttingList() {
		Criteria criteria = sessionFactory.getCurrentSession().createCriteria(CapacityMasterModel.class);
		criteria.add(Restrictions.or(Restrictions.eq("isDeleted", Boolean.FALSE), Restrictions.isNull("isDeleted")));
		criteria.add(Restrictions.eq("processName", PVC_CARD_CUTTING_PROCESS));
		criteria.addOrder(Order.desc("fromDate"));
		criteria.addOrder(Order.desc("capacityMasterAutoId"));
		return criteria.list();
	}

	@Override
	public Date findLastPvcCardCuttingScheduleDate() {
		SQLQuery query = sessionFactory.getCurrentSession().createSQLQuery(LAST_SCHEDULE_DATE_BY_PROCESS_SQL);
		query.setParameter("processName", PVC_CARD_CUTTING_PROCESS);
		Object result = query.uniqueResult();
		Date parsed = toDate(result);
		if (parsed != null) {
			return parsed;
		}
		if (result != null) {
			try {
				String str = result.toString().trim();
				if (str.length() >= 10) {
					return new SimpleDateFormat("dd-MMM-yyyy").parse(str.substring(0, 10));
				}
			} catch (Exception ignored) {
				// fallback if unparseable
			}
		}
		return null;
	}
}
