package com.psipl.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.SQLQuery;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.psipl.DTO.DepartmentwiseDTO;
import com.psipl.DTO.JobDetailDTO;

@Repository
public class DepartmentwiseDAOImpl implements DepartmentwiseDAO {

	@Autowired
	private SessionFactory sessionFactory;

	private static final String SQL = "SELECT ROW_NUMBER() OVER (ORDER BY psd.PlanDatetime, "
			+ "psd.PlanningSubDetailAutoId) AS SerialNo, psd.PlanningSubDetailAutoId, "
			+ "jd.JobDetailAutoId, jd.JobId, jd.RequisitionSlipNo, jcm.JobCategoryName, "
			+ "jscm.JobName AS JobSubCategory, jd.Quantity, cm.ClientName, psd.PlanQuantity, "
//			+ "FORMAT(psd.PlanDatetime, 'dd-MMM-yyyy') AS PlanDate, "
//			+ "FORMAT(psd.PlanDatetime, 'yyyy-MMM-dd') AS MyPlanDate, "

			+ "REPLACE(CONVERT(varchar(11), psd.PlanDatetime, 106), ' ', '-') AS PlanDate,"
			+ "CONVERT(varchar(4), psd.PlanDatetime, 112) + '-' + LEFT(DATENAME(month, psd.PlanDatetime), 3) + '-' + RIGHT('0' + DATENAME(day, psd.PlanDatetime), 2) AS MyPlanDate,"

			+ "psd.ProcessName, psd.SubProcessName, psd.MachineName FROM JobDetail jd "
			+ "INNER JOIN PlanningSubDetail psd ON jd.JobDetailAutoId = psd.JobDetailAutoId "
			+ "INNER JOIN ProcessDetail pd ON psd.ProcessDetailAutoId = pd.ProcessDetailAutoId "
			+ "INNER JOIN JobCategoryMaster jcm ON jd.JobCategory = jcm.JobCategoryMasterAutoId "
			+ "INNER JOIN JobSubcategoryMaster jscm ON jd.JobSubCategory = jscm.JobSubCategoryAutoId "
			+ "LEFT JOIN ClientMaster cm ON jd.ClientID = cm.ClientMasterAutoId "
			+ "WHERE jd.JobStatus = 'Pending' AND psd.ProcessName = :processName "
			+ "AND pd.ProcessStatus = 'Pending' AND jd.IsDeleted = 0 AND pd.IsDeleted = 0 "
			+ "ORDER BY psd.PlanDatetime, psd.PlanningSubDetailAutoId";

	@Override
	public List<DepartmentwiseDTO> findDepartmentwiseList(String processName) {

		List<DepartmentwiseDTO> departmentwiseList = new ArrayList<DepartmentwiseDTO>();
		SQLQuery query = sessionFactory.getCurrentSession().createSQLQuery(SQL);
		query.setParameter("processName", processName);

		List<Object[]> rows = query.list();
		for (Object[] row : rows) {
			DepartmentwiseDTO dto = new DepartmentwiseDTO();

			dto.setSerialNo(toLong(row[0]));
			dto.setPlanningSubDetailAutoId(toInteger(row[1]));
			dto.setJobDetailAutoId(toInteger(row[2]));
			dto.setJobId(toInteger(row[3]));
			dto.setRequisitionSlipNo(toInteger(row[4]));

			dto.setJobCategoryName(toStringValue(row[5]));
			dto.setJobSubCategory(toStringValue(row[6]));
			dto.setQuantity(toInteger(row[7]));
			dto.setClientName(toStringValue(row[8]));
			dto.setPlanQuantity(toInteger(row[9]));

			dto.setPlanDate(toStringValue(row[10]));
			dto.setMyPlanDate(toStringValue(row[11]));

			dto.setProcessName(toStringValue(row[12]));
			dto.setSubProcessName(toStringValue(row[13]));
			dto.setMachineName(toStringValue(row[14]));

			departmentwiseList.add(dto);
		}

		return departmentwiseList;
	}

	private Integer toInteger(Object value) {
		return value == null ? null : ((Number) value).intValue();
	}

	private Long toLong(Object value) {
		return value == null ? null : ((Number) value).longValue();
	}

	private String toStringValue(Object value) {
		return value == null ? null : value.toString();
	}

	@Override
	public List<String> findDistinctProcessNames() {

//		String sql = "SELECT DISTINCT ProcessName FROM dbo.ProcessDetail WHERE ProcessName IS NOT NULL "
//				+ "AND LTRIM(RTRIM(ProcessName)) <> '' " + "ORDER BY ProcessName";

		String sql = "select ProcessName from ProcessMaster order by ProcessNo";
		return sessionFactory.getCurrentSession().createSQLQuery(sql).list();
	}

//	@Override
//	@SuppressWarnings("unchecked")
//	public List<String> findProcessNamesUserwise(String viewProcess) {
//	    String sql = "SELECT ProcessName FROM [dbo].[ProcessMaster] WHERE ProcessAutoId IN ("
//	    		+ viewProcess + ")";
//	    
//	    return sessionFactory.getCurrentSession()
//	            .createNativeQuery(sql)
//	            .list();
//	}

	@Override
	@SuppressWarnings("unchecked")
	public List<String> findProcessNamesUserwise(String viewProcess) {
		// 1. Convert comma-separated string to a List of Integers
		List<Integer> processIds = new ArrayList<>();
		if (viewProcess != null && !viewProcess.trim().isEmpty()) {
			for (String id : viewProcess.split(",")) {
				processIds.add(Integer.parseInt(id.trim()));
			}
		}

		// Fallback or empty check if list is empty to prevent SQL syntax errors
		if (processIds.isEmpty()) {
			processIds.add(0); // or return an empty list directly
		}

		String sql = "SELECT ProcessName FROM [dbo].[ProcessMaster] WHERE ProcessAutoId IN (:processIds) ORDER BY ProcessNo";
		return sessionFactory.getCurrentSession().createNativeQuery(sql).setParameterList("processIds", processIds).list();
	}

	@Override
	public List<JobDetailDTO> findJobDetailsCustomList(String filterType, String data) {
		StringBuilder sql = new StringBuilder();
		sql.append("SELECT ROW_NUMBER() OVER (ORDER BY JD.JobDetailAutoId DESC) AS SerialNo, ")
				.append("JD.JobDetailAutoId, JD.JobId, JD.RequisitionSlipNo, SU.Name AS SalesUserName, ")
				.append("IU.Name AS InchargeUserName, JCM.JobCategoryName, JSCM.JobName AS SubCategory, ")
				.append("JD.Quantity, JD.JobGivenDateTime, JD.ExpectedDeliveyDate, JGU.Name AS JobGivenUserName, ")
				.append("CASE WHEN UPPER(ISNULL(JD.JobStatus, '')) = 'HOLD' THEN 'Hold' ")
				.append("WHEN PSD.DoneQuantity IS NULL THEN 'Pending' ")
				.append("WHEN PSD.DoneQuantity = JD.Quantity THEN 'InProcess' ELSE 'InProcess' END AS ComputedJobStatus, ")
				.append("CM.ClientName, JD.ApprovalTypeFlag, JD.HoldReason ").append("FROM JobDetail JD ")
				.append("INNER JOIN JobSubcategoryMaster JSCM ON JD.JobSubCategory = JSCM.JobSubCategoryAutoId ")
				.append("INNER JOIN JobCategoryMaster JCM ON JD.JobCategory = JCM.JobCategoryMasterAutoId ")
				.append("INNER JOIN ClientMaster CM ON CM.ClientMasterAutoId = JD.ClientID ")
				.append("INNER JOIN XUserInfo SU ON SU.UserId = JD.SalesId ")
				.append("INNER JOIN XUserInfo IU ON IU.UserId = JD.InchargeId ")
				.append("INNER JOIN XUserInfo JGU ON JGU.UserId = JD.JobGivenUserId ")
				.append("LEFT JOIN (SELECT JobDetailAutoId, SUM(DoneQuantity) AS DoneQuantity FROM ProcessSubDetail WHERE ProcessIsDeleted = 0 GROUP BY JobDetailAutoId) PSD ")
				.append("ON PSD.JobDetailAutoId = JD.JobDetailAutoId ")
				.append("WHERE JD.JobStatus IN ('Pending', 'Hold') AND JD.IsDeleted = 0 "); // Updated to match your
																							// base SQL criteria

		// Dynamic Search Filter Logic
		boolean hasFilter = filterType != null && !filterType.trim().isEmpty() && data != null
				&& !data.trim().isEmpty();
		if (hasFilter) {
			filterType = filterType.trim();
			data = data.trim();

			switch (filterType) {
			case "jobId":
				sql.append("AND JD.JobId = :searchValInt ");
				break;
			case "requisitionSlipNo":
				sql.append("AND JD.RequisitionSlipNo = :searchValInt ");
				break;
			case "poNo":
				sql.append("AND JD.PoNo LIKE :searchValStr ");
				break;
			case "jobStatus":
				sql.append("AND JD.JobStatus LIKE :searchValStr ");
				break;
			case "typeOfJob":
				sql.append("AND JD.TypeOfJob LIKE :searchValStr ");
				break;
			}
		}

		sql.append("ORDER BY JD.ApprovalTypeFlag ASC");

		SQLQuery query = sessionFactory.getCurrentSession().createSQLQuery(sql.toString());

		if (hasFilter) {
			if (filterType.equals("jobId") || filterType.equals("requisitionSlipNo")) {
				try {
					query.setParameter("searchValInt", Integer.parseInt(data));
				} catch (NumberFormatException e) {
					query.setParameter("searchValInt", -1); // fallback if non-numeric entered
				}
			} else {
				query.setParameter("searchValStr", "%" + data + "%");
			}
		}

		// Execute query and map rows to JobDetailDTO
		List<Object[]> rows = query.list();
		List<JobDetailDTO> list = new ArrayList<>();

		for (Object[] row : rows) {
			try {
				JobDetailDTO dto = new JobDetailDTO();
				dto.setSerialNo(toLong(row[0]));
				dto.setJobDetailAutoId(toInt(row[1]));
				dto.setJobId(toInt(row[2]));
				dto.setRequisitionSlipNo(toInt(row[3]));
				dto.setSalesUserName(row[4] != null ? row[4].toString() : null);
				dto.setInchargeUserName(row[5] != null ? row[5].toString() : null);
				dto.setJobCategoryName(row[6] != null ? row[6].toString() : null);
				dto.setSubCategory(row[7] != null ? row[7].toString() : null);
				dto.setQuantity(toInt(row[8]));
				dto.setJobGivenDateTime(toDate(row[9]));
				dto.setExpectedDeliveyDate(toDate(row[10]));
				dto.setJobGivenUserName(row[11] != null ? row[11].toString() : null);
				dto.setJobStatus(row[12] != null ? row[12].toString() : null);
				dto.setClientName(row[13] != null ? row[13].toString() : null);
				dto.setApprovalTypeFlag(toInt(row[14]));
				dto.setHoldReason(row[15] != null ? row[15].toString() : null);

				list.add(dto);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return list;
	}

	// Safe helper method to convert database values to Integer
	private Integer toInt(Object value) {
		if (value == null) {
			return null;
		}
		if (value instanceof Number) {
			return ((Number) value).intValue();
		}
		if (value instanceof Boolean) {
			return ((Boolean) value) ? 1 : 0;
		}
		try {
			return Integer.parseInt(value.toString());
		} catch (NumberFormatException e) {
			return null;
		}
	}

	// Safe helper method to convert database date/timestamp to java.util.Date
	private Date toDate(Object value) {
		if (value == null) {
			return null;
		}
		if (value instanceof java.util.Date) {
			return (java.util.Date) value;
		}
		if (value instanceof java.sql.Timestamp) {
			return new Date(((java.sql.Timestamp) value).getTime());
		}
		if (value instanceof java.sql.Date) {
			return new Date(((java.sql.Date) value).getTime());
		}
		return null;
	}

	@SuppressWarnings("deprecation")
	@Override
	public Map<Integer, Date> getJobPlanDateMap(String jobDetailAutoIds) {
		Map<Integer, Date> planDateMap = new HashMap<>();

		if (jobDetailAutoIds == null || jobDetailAutoIds.trim().isEmpty()) {
			return planDateMap;
		}

		String sql = "WITH CTE AS (" + "    SELECT JobDetailAutoId, PlanDatetime, " + "        ROW_NUMBER() OVER ("
				+ "            PARTITION BY JobDetailAutoId " + "            ORDER BY PlanDatetime DESC"
				+ "        ) AS rn FROM [dbo].[PlanningSubDetail] " + "    WHERE JobDetailAutoId IN ("
				+ jobDetailAutoIds + ")" + ") " + "SELECT JobDetailAutoId, PlanDatetime " + "FROM CTE WHERE rn = 1";

		try {
			SQLQuery query = sessionFactory.getCurrentSession().createSQLQuery(sql);
			List<Object[]> rows = query.list();

			for (Object[] row : rows) {
				Integer jobDetailAutoId = toInt(row[0]);
				Date planDatetime = toDate(row[1]);

				if (jobDetailAutoId != null && planDatetime != null) {
					planDateMap.put(jobDetailAutoId, planDatetime);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return planDateMap;
	}

}