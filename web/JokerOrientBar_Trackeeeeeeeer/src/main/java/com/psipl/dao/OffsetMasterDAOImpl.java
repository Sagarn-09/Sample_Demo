package com.psipl.dao;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.SQLQuery;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.psipl.model.OffsetMasterModel;

@Repository
public class OffsetMasterDAOImpl implements OffsetMasterDAO {

	@Autowired
	private SessionFactory sessionFactory;

	private static final String DISTINCT_MACHINES_SQL = "SELECT DISTINCT MachineName FROM [dbo].[OffsetMaster] "
			+ "WHERE MachineName IS NOT NULL AND LTRIM(RTRIM(MachineName)) <> '' "
			+ "AND (IsDeleted = 0 OR IsDeleted IS NULL) "
			+ "ORDER BY MachineName";

	private static final String LAST_SCHEDULE_DATE_BY_MACHINE_SQL = "SELECT MAX(ScheduleDate) FROM ("
			+ "  SELECT FromDate AS ScheduleDate FROM [dbo].[OffsetMaster] "
			+ "  WHERE REPLACE(LTRIM(RTRIM(MachineName)), ' ', '') = REPLACE(LTRIM(RTRIM(:machineName)), ' ', '') "
			+ "  AND FromDate IS NOT NULL AND (IsDeleted = 0 OR IsDeleted IS NULL) "
			+ "  UNION ALL "
			+ "  SELECT ToDate AS ScheduleDate FROM [dbo].[OffsetMaster] "
			+ "  WHERE REPLACE(LTRIM(RTRIM(MachineName)), ' ', '') = REPLACE(LTRIM(RTRIM(:machineName)), ' ', '') "
			+ "  AND ToDate IS NOT NULL AND (IsDeleted = 0 OR IsDeleted IS NULL)"
			+ ") AS MachineDates";

	@Override
	@SuppressWarnings("unchecked")
	public List<String> findDistinctMachineNames() {
		SQLQuery query = sessionFactory.getCurrentSession().createSQLQuery(DISTINCT_MACHINES_SQL);
		List<Object> rawList = query.list();
		List<String> machineNames = new ArrayList<String>();
		for (Object item : rawList) {
			if (item != null && !item.toString().trim().isEmpty()) {
				machineNames.add(item.toString().trim());
			}
		}
		return machineNames;
	}

	@Override
	@SuppressWarnings({ "unchecked", "deprecation" })
	public List<OffsetMasterModel> findOffsetMasterList(String machineName) {
		Criteria criteria = sessionFactory.getCurrentSession().createCriteria(OffsetMasterModel.class);
		criteria.add(Restrictions.or(Restrictions.eq("isDeleted", Boolean.FALSE), Restrictions.isNull("isDeleted")));

		if (machineName != null && !machineName.trim().isEmpty()) {
			criteria.add(Restrictions.eq("machineName", machineName.trim()));
		}

		criteria.addOrder(Order.desc("fromDate"));
		criteria.addOrder(Order.desc("offsetMasterAutoId"));
		return criteria.list();
	}

	@Override
	public Date findLastJobScheduleDate(String machineName) {
		if (machineName == null || machineName.trim().isEmpty()) {
			return null;
		}
		SQLQuery query = sessionFactory.getCurrentSession().createSQLQuery(LAST_SCHEDULE_DATE_BY_MACHINE_SQL);
		query.setParameter("machineName", machineName.trim());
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

}
