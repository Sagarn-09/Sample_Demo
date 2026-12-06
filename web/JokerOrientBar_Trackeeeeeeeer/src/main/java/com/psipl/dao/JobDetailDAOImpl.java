package com.psipl.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.transaction.Transactional;

import org.hibernate.Criteria;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.psipl.DTO.JobDetailDTO;
import com.psipl.DTO.JobProductionTrackingDTO;
import com.psipl.bean.JobDetailBean;
import com.psipl.bean.UserBean;
import com.psipl.common.Common;
import com.psipl.common.Logger;
import com.psipl.model.ClientMasterModel;
import com.psipl.model.DeleteJobDetailModel;
import com.psipl.model.JobCategoryMasterModel;
import com.psipl.model.JobDetailModel;
import com.psipl.model.JobSubCategoryMasterModel;
import com.psipl.model.ProcessSubDetailModel;

@Repository
public class JobDetailDAOImpl implements JobDetailDAO {

	@Autowired
	private SessionFactory sessionFactory;

	@Override
	public void save(JobDetailModel jobDetail) {
		sessionFactory.getCurrentSession().saveOrUpdate(jobDetail);
	}

	@SuppressWarnings({ "unchecked", "deprecation" })
	@Transactional
	@Override
	public List<JobDetailModel> findAll() {
		List<JobDetailModel> JobDetail = sessionFactory.getCurrentSession().createCriteria(JobDetailModel.class).list();
		return JobDetail;
	}

	@SuppressWarnings("deprecation")
	@Transactional
	@Override
	public Long findAllCounts(JobDetailBean bean) {

		Criteria criteria = sessionFactory.getCurrentSession().createCriteria(JobDetailModel.class);

		if (bean.getFromDate() != null && bean.getToDate() != null) {
			Date maxDate = Common.getEndDate(bean.getToDate());
			criteria.add(Restrictions.between("createdOn", bean.getFromDate(), maxDate));
		}

		if (bean.getFilterType() != null && bean.getFilterType().length() > 1 && bean.getData() != null
				&& !bean.getData().trim().isEmpty()) {
			criteria.add(Restrictions.like(bean.getFilterType(), bean.getData().trim(), MatchMode.ANYWHERE));
		}

		criteria.add(Restrictions.ne("jobStatus", "Done"));

		// Count records
		criteria.setProjection(Projections.rowCount());
		return (Long) criteria.uniqueResult();
	}

	@Transactional
	@Override
	@SuppressWarnings({ "unchecked", "deprecation" })
	public List<JobDetailModel> findAllFilter(JobDetailBean bean) {

		Criteria criteria = sessionFactory.getCurrentSession().createCriteria(JobDetailModel.class);

		if (bean.getFromDate() != null && bean.getToDate() != null) {
			Date maxDate = Common.getEndDate(bean.getToDate());
			criteria.add(Restrictions.between("createdOn", bean.getFromDate(), maxDate));
		}

		if (bean.getFilterType() != null && bean.getFilterType().length() > 1 && bean.getData() != null
				&& !bean.getData().trim().isEmpty()) {
			criteria.add(Restrictions.like(bean.getFilterType(), bean.getData().trim(), MatchMode.ANYWHERE));
		}

		criteria.add(Restrictions.ne("jobStatus", "Done"));

		int pageSize = 10;
		int pageNumber = (bean.getJobId() > 0) ? bean.getJobId() : 1;
		criteria.setFirstResult((pageNumber - 1) * pageSize);
		criteria.setMaxResults(pageSize);
		return criteria.list();
	}

	@Transactional
	@Override
	@SuppressWarnings({ "unchecked", "deprecation" })
	public List<JobDetailModel> findAllFilterExcel(JobDetailBean bean) {

		Criteria criteria = sessionFactory.getCurrentSession().createCriteria(JobDetailModel.class);

		if (bean.getFromDate() != null && bean.getToDate() != null) {
			Date maxDate = Common.getEndDate(bean.getToDate());
			criteria.add(Restrictions.between("createdOn", bean.getFromDate(), maxDate));
		}

		if (bean.getFilterType() != null && bean.getFilterType().length() > 1 && bean.getData() != null
				&& !bean.getData().trim().isEmpty()) {
			criteria.add(Restrictions.like(bean.getFilterType(), bean.getData().trim(), MatchMode.ANYWHERE));
		}

		criteria.add(Restrictions.ne("jobStatus", "Done"));
		criteria.addOrder(Order.desc("jobId"));

		return criteria.list();
	}

	@SuppressWarnings("unchecked")
	@Override
	@Transactional
	public List<Object[]> findProcessStatusQuantities() {

		String sql = "WITH ProcessQty AS ( " + "SELECT JobDetailAutoId, JobQuantity, " + " ROW_NUMBER() OVER ( "
				+ "PARTITION BY JobDetailAutoId  ORDER BY ProcessDetailAutoId ) AS rn " + "FROM ProcessDetail "
				+ "WHERE IsDeleted = 0 OR IsDeleted IS NULL " + "), DoneQty AS ( " + "    SELECT JobDetailAutoId, "
				+ "SUM(DoneQuantity) AS DoneQuantity " + "    FROM ProcessSubDetail " + "WHERE ProcessIsDeleted = 0 "
				+ "    GROUP BY JobDetailAutoId " + ") " + "SELECT p.JobDetailAutoId, p.JobQuantity, "
				+ " COALESCE(d.DoneQuantity, 0) AS DoneQuantity " + "FROM ProcessQty p " + "LEFT JOIN DoneQty d "
				+ "  ON d.JobDetailAutoId = p.JobDetailAutoId " + "WHERE p.rn = 1";

		return sessionFactory.getCurrentSession().createSQLQuery(sql).list();
	}

	@Override
	public List<UserBean> findUsersByType(String userType) {
		// Wrap the ID column with CAST(... AS INT) to ensure it returns a whole number
		String sql = "SELECT CAST(UserId AS INT) AS id, name AS name, userName AS userName " + "FROM [dbo].[XUserInfo] "
				+ "WHERE UserType = :userType AND IsDeleted = 0 " + "ORDER BY Name";

		return sessionFactory.getCurrentSession().createSQLQuery(sql).setParameter("userType", userType)
				.setResultTransformer(Transformers.aliasToBean(UserBean.class)).list();
	}

	@Override
	public List<UserBean> findInchargeUsers() {
		String sql = "SELECT CAST(UserId AS INT) AS id, name AS name, userName AS userName " + "FROM [dbo].[XUserInfo] "
				+ "WHERE UserType = 'Incharge' AND IsDeleted = 0 " + "ORDER BY Name";

		return sessionFactory.getCurrentSession().createSQLQuery(sql)
				.setResultTransformer(Transformers.aliasToBean(UserBean.class)).list();
	}

//	@Override
//	@Transactional // Ensures both tables save successfully or rollback together
//    public void saveJobDetailWithProcesses(JobDetailModel jobDetailModel, String[] selectedProcesses) {
//        Session session = sessionFactory.getCurrentSession();
//
//        // Step 1: Save JobDetail and get the generated primary key (JobDetailAutoId)
//        Serializable generatedId = session.save(jobDetailModel);
//        Integer jobDetailAutoId = (Integer) generatedId;
//
//        // Step 2: If processes were checked, insert them into ProcessDetail table
//        if (selectedProcesses != null && selectedProcesses.length > 0 && jobDetailAutoId != null) {
//            for (String processName : selectedProcesses) {
//                ProcessSubDetailModel processModel = new ProcessSubDetailModel();
//                
//                processModel.setJobDetailAutoId(jobDetailAutoId);
//                processModel.setProcessName(processName);
//                processModel.setJobQuantity(jobDetailModel.getQuantity()); 
//                processModel.setBalanceQuantity(jobDetailModel.getQuantity());
//                processModel.setDoneQuantity(0);
//                processModel.setProcessIsDeleted(false);
//                processModel.setAddDateTime(new Date());
//                
//                // Save each process row
//                session.save(processModel);
//            }
//        }
//    }

	@Override
	@Transactional
	public void saveJobDetailWithProcesses(JobDetailModel jobDetailModel, String[] selectedProcesses) {
		Session session = sessionFactory.getCurrentSession();

		// 1. ClientMasterModel
		if (jobDetailModel.getClientID() != null) {
			Integer clientId = jobDetailModel.getClientID().getClientMasterAutoId();
			if (clientId != null && clientId > 0) {
				jobDetailModel.setClientID(session.get(ClientMasterModel.class, clientId));
			} else {
				jobDetailModel.setClientID(null);
			}
		}

		// 2. JobCategoryMasterModel
		if (jobDetailModel.getJobCategory() != null) {
			Integer categoryId = jobDetailModel.getJobCategory().getJobCategoryMasterAutoId();
			if (categoryId != null && categoryId > 0) {
				jobDetailModel.setJobCategory(session.get(JobCategoryMasterModel.class, categoryId));
			} else {
				jobDetailModel.setJobCategory(null);
			}
		}

		// 3. JobSubCategoryMasterModel
		if (jobDetailModel.getJobSubCategory() != null) {
			Integer subCategoryId = jobDetailModel.getJobSubCategory().getJobSubCategoryAutoId();
			if (subCategoryId != null && subCategoryId > 0) {
				jobDetailModel.setJobSubCategory(session.get(JobSubCategoryMasterModel.class, subCategoryId));
			} else {
				jobDetailModel.setJobSubCategory(null);
			}
		}

		// 4. salesId (UserModel) - replace getUserId() if UserModel uses getId()
		if (jobDetailModel.getSalesId() != null) {
			Integer salesUserId = jobDetailModel.getSalesId().getId();
			if (salesUserId != null && salesUserId > 0) {
				jobDetailModel.setSalesId(session.get(jobDetailModel.getSalesId().getClass(), salesUserId));
			} else {
				jobDetailModel.setSalesId(null);
			}
		}

		// 5. userId (UserModel) - replace getUserId() if UserModel uses getId()
		if (jobDetailModel.getUserId() != null) {
			Integer createdById = jobDetailModel.getUserId().getId();
			if (createdById != null && createdById > 0) {
				jobDetailModel.setUserId(session.get(jobDetailModel.getUserId().getClass(), createdById));
			} else {
				jobDetailModel.setUserId(null);
			}
		}

		Integer existingId = jobDetailModel.getJobDetailAutoId();
		boolean isUpdate = existingId != null && existingId > 0;

		JobDetailModel targetModel = jobDetailModel;
		if (isUpdate) {
			targetModel = (JobDetailModel) session.merge(jobDetailModel);
		} else {
			session.saveOrUpdate(jobDetailModel);
		}

		Integer jobDetailAutoId = targetModel.getJobDetailAutoId();

		if (isUpdate && jobDetailAutoId != null) {
			String markDeletedSql = "UPDATE ProcessSubDetail SET ProcessIsDeleted = 1 WHERE JobDetailAutoId = :jobDetailAutoId";
			session.createSQLQuery(markDeletedSql).setParameter("jobDetailAutoId", jobDetailAutoId).executeUpdate();
		}

		if (selectedProcesses != null && selectedProcesses.length > 0 && jobDetailAutoId != null) {
			for (String processName : selectedProcesses) {
				if (processName != null && !processName.trim().isEmpty()) {
					ProcessSubDetailModel processModel = new ProcessSubDetailModel();
					processModel.setJobDetailAutoId(jobDetailAutoId);
					processModel.setProcessName(processName.trim());
					processModel.setJobQuantity(targetModel.getQuantity());
					processModel.setBalanceQuantity(targetModel.getQuantity());
					processModel.setDoneQuantity(0);
					processModel.setProcessIsDeleted(false);
					processModel.setAddDateTime(new Date());

					session.save(processModel);
				}
			}
		}
	}

	@Override
	public List<JobDetailDTO> findPendingRegularJobDetails(String filterType, String data) {
		StringBuilder sql = new StringBuilder();
		sql.append("SELECT ROW_NUMBER() OVER (ORDER BY jd.JobGivenDateTime ASC) AS SerialNo, ")
				.append("jd.JobDetailAutoId, jd.JobId, jd.RequisitionSlipNo, ")
				.append("SalesUser.Name AS SalesUserName, InchargeUser.Name AS InchargeUserName, ")
				.append("jcm.JobCategoryName, jscm.JobName AS SubCategory, jd.Quantity, ")
				.append("jd.JobGivenDateTime, jd.ExpectedDeliveyDate, JobGivenUser.Name AS JobGivenUserName, ")
				.append("CASE WHEN ISNULL(ProcStats.TotalProcesses, 0) = 0 OR ProcStats.MatchedProcesses = 0 THEN 'Pending' ")
				.append("WHEN ProcStats.MatchedProcesses = ProcStats.TotalProcesses THEN 'Done' ")
				.append("ELSE 'InProcess' END AS CalculatedJobStatus, ").append("cm.ClientName ")
				.append("FROM JobDetail AS jd ")
				.append("INNER JOIN JobCategoryMaster AS jcm ON jd.JobCategory = jcm.JobCategoryMasterAutoId ")
				.append("INNER JOIN JobSubcategoryMaster AS jscm ON jd.JobSubCategory = jscm.JobSubCategoryAutoId ")
				.append("INNER JOIN ClientMaster AS cm ON jd.ClientID = cm.ClientMasterAutoId ")
				.append("INNER JOIN XUserInfo AS SalesUser ON jd.SalesId = SalesUser.UserId ")
				.append("INNER JOIN XUserInfo AS InchargeUser ON jd.InchargeId = InchargeUser.UserId ")
				.append("INNER JOIN XUserInfo AS JobGivenUser ON jd.JobGivenUserId = JobGivenUser.UserId ")
				.append("OUTER APPLY ( ").append("    SELECT COUNT(*) AS TotalProcesses, ")
				.append("    SUM(CASE WHEN ProcessSummary.JobQuantity = ProcessSummary.PlanQty THEN 1 ELSE 0 END) AS MatchedProcesses ")
				.append("    FROM ( ")
				.append("        SELECT pd.ProcessDetailAutoId, pd.JobQuantity, ISNULL(SUM(psd.PlanQuantity), 0) AS PlanQty ")
				.append("        FROM ProcessDetail AS pd ")
				.append("        LEFT JOIN PlanningSubDetail AS psd ON pd.ProcessDetailAutoId = psd.ProcessDetailAutoId ")
				.append("        WHERE pd.JobDetailAutoId = jd.JobDetailAutoId AND pd.IsDeleted = 0 ")
				.append("        GROUP BY pd.ProcessDetailAutoId, pd.JobQuantity ").append("    ) AS ProcessSummary ")
				.append(") AS ProcStats ")
				.append("WHERE jd.JobStatus = 'Pending' AND jd.TypeOfJob = 'Regular' AND jd.IsDeleted = 0 ");

		boolean hasFilter = filterType != null && !filterType.trim().isEmpty() && data != null
				&& !data.trim().isEmpty();

		if (hasFilter) {
			filterType = filterType.trim();
			data = data.trim();

			switch (filterType) {
			case "jobId":
				sql.append("AND jd.JobId = :searchValInt ");
				break;
			case "requisitionSlipNo":
				sql.append("AND jd.RequisitionSlipNo = :searchValInt ");
				break;
			case "poNo":
				sql.append("AND jd.PoNo LIKE :searchValStr ");
				break;
			case "jobStatus":
				sql.append("AND jd.JobStatus LIKE :searchValStr ");
				break;
			case "typeOfJob":
				sql.append("AND jd.TypeOfJob LIKE :searchValStr ");
				break;
			default:
				hasFilter = false;
				break;
			}
		}

		sql.append("ORDER BY jd.JobGivenDateTime ASC");

		SQLQuery query = sessionFactory.getCurrentSession().createSQLQuery(sql.toString());

		if (hasFilter) {
			if ("jobId".equals(filterType) || "requisitionSlipNo".equals(filterType)) {
				try {
					query.setParameter("searchValInt", Integer.parseInt(data));
				} catch (NumberFormatException e) {
					query.setParameter("searchValInt", -1);
				}
			} else {
				query.setParameter("searchValStr", "%" + data + "%");
			}
		}

		@SuppressWarnings("unchecked")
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
				dto.setRowStyle(resolveRowStyle(dto));

				list.add(dto);
			} catch (Exception e) {
				Logger.logError("Error mapping JobDetailDTO row in findPendingRegularJobDetails", e);
			}
		}

		return list;
	}

	private String resolveRowStyle(JobDetailDTO dto) {
		String status = dto.getJobStatus() != null ? dto.getJobStatus().trim() : "";
		Date expectedDate = dto.getExpectedDeliveyDate();

		// Done -> Green
		if ("Done".equalsIgnoreCase(status)) {
			return "row-done";
		}

		// Normalize current date to 00:00:00.000
		java.util.Calendar nowCal = java.util.Calendar.getInstance();
		nowCal.set(java.util.Calendar.HOUR_OF_DAY, 0);
		nowCal.set(java.util.Calendar.MINUTE, 0);
		nowCal.set(java.util.Calendar.SECOND, 0);
		nowCal.set(java.util.Calendar.MILLISECOND, 0);

		java.util.Calendar expCal = null;
		if (expectedDate != null) {
			expCal = java.util.Calendar.getInstance();
			expCal.setTime(new Date(expectedDate.getTime()));
			expCal.set(java.util.Calendar.HOUR_OF_DAY, 0);
			expCal.set(java.util.Calendar.MINUTE, 0);
			expCal.set(java.util.Calendar.SECOND, 0);
			expCal.set(java.util.Calendar.MILLISECOND, 0);
		}

		boolean currentGreaterThanExpected = expCal != null && expCal.before(nowCal); // currentDate > expectedDate
		boolean currentLessThanExpected = expCal != null && expCal.after(nowCal); // currentDate < expectedDate
																					// (expectedDate > currentDate)

		if ("Pending".equalsIgnoreCase(status)) {
			if (currentLessThanExpected) {
				return "row-pending"; // Red: expectedDate > currentDate & Pending
			}
			if (currentGreaterThanExpected) {
				return "row-delayed"; // Brown: expectedDate < currentDate & Pending
			}
			return "row-pending"; // Red: expectedDate == currentDate (or null) & Pending
		}

		if ("InProcess".equalsIgnoreCase(status)) {
			if (currentGreaterThanExpected) {
				return "row-delayed"; // Brown: expectedDate < currentDate & InProcess
			}
			return "row-inprocess"; // Blue: expectedDate >= currentDate (or null) & InProcess
		}

		return currentGreaterThanExpected ? "row-delayed" : "row-inprocess";
	}

	private Long toLong(Object value) {
		if (value == null)
			return null;
		if (value instanceof Number)
			return ((Number) value).longValue();
		try {
			return Long.parseLong(value.toString());
		} catch (Exception e) {
			return null;
		}
	}

	private Integer toInt(Object value) {
		if (value == null)
			return null;
		if (value instanceof Number)
			return ((Number) value).intValue();
		try {
			return Integer.parseInt(value.toString());
		} catch (Exception e) {
			return null;
		}
	}

	private Date toDate(Object value) {
		if (value == null)
			return null;
		if (value instanceof java.util.Date)
			return (java.util.Date) value;
		if (value instanceof java.sql.Timestamp)
			return new Date(((java.sql.Timestamp) value).getTime());
		if (value instanceof java.sql.Date)
			return new Date(((java.sql.Date) value).getTime());
		return null;
	}

	@Override
	@Transactional
	public Integer getNextJobId() {
		String sql = "SELECT COALESCE(MAX(JobId), 0) FROM JobDetail WHERE (IsDeleted = 0 OR IsDeleted IS NULL)";
		Object result = sessionFactory.getCurrentSession().createSQLQuery(sql).uniqueResult();
		int maxJobId = 0;
		if (result instanceof Number) {
			maxJobId = ((Number) result).intValue();
		} else if (result != null) {
			try {
				maxJobId = Integer.parseInt(result.toString().trim());
			} catch (NumberFormatException ignored) {
				maxJobId = 0;
			}
		}
		return maxJobId + 1;
	}

	@Override
	@Transactional
	@SuppressWarnings("deprecation")
	public JobDetailModel findByJobId(Integer jobId) {
		if (jobId <= 0) {
			return null;
		}
		Criteria criteria = sessionFactory.getCurrentSession().createCriteria(JobDetailModel.class);
		criteria.add(Restrictions.eq("jobId", jobId));
		criteria.add(Restrictions.or(Restrictions.eq("isDeleted", false), Restrictions.isNull("isDeleted")));
		return (JobDetailModel) criteria.uniqueResult();
	}

	@Override
	@Transactional
	@SuppressWarnings("unchecked")
	public List<String> findActiveProcessNamesByJobAutoId(Integer jobDetailAutoId) {
		if (jobDetailAutoId == null) {
			return java.util.Collections.emptyList();
		}

		String sql = "SELECT DISTINCT LTRIM(RTRIM(ProcessName)) FROM ProcessSubDetail "
				+ "WHERE JobDetailAutoId = :jobDetailAutoId "
				+ "AND (ProcessIsDeleted = 0 OR ProcessIsDeleted IS NULL)";

		List<Object> rows = sessionFactory.getCurrentSession().createSQLQuery(sql)
				.setParameter("jobDetailAutoId", jobDetailAutoId).list();

		List<String> processNames = new java.util.ArrayList<>();
		for (Object row : rows) {
			if (row != null && !row.toString().trim().isEmpty()) {
				processNames.add(row.toString().trim());
			}
		}
		return processNames;
	}

	@Override
	public void saveUpdate(String actionType, JobDetailModel existingModel, UserBean loggedInUser, String remark,
			String holdReasonValue) {
		Session session = sessionFactory.getCurrentSession();

		Integer actionUserId = null;
		if (loggedInUser != null && loggedInUser.getId() != null) {
			actionUserId = loggedInUser.getId();
		} else if (existingModel.getUserId() != null) {
			actionUserId = existingModel.getUserId().getId();
		}

		String trimmedRemark = remark != null ? remark.trim() : "";
		if (trimmedRemark.length() > 500) {
			trimmedRemark = trimmedRemark.substring(0, 500);
		}

		String auditHoldReason = null;

		if ("Delete".equalsIgnoreCase(actionType)) {
			existingModel.setIsDeleted(true);
			auditHoldReason = null;
		} else if ("Hold".equalsIgnoreCase(actionType)) {
			String hr = holdReasonValue != null ? holdReasonValue.trim() : "";
			if (hr.length() > 100) {
				hr = hr.substring(0, 100);
			}
			existingModel.setJobStatus("Hold");
			existingModel.setHoldReason(hr);
			auditHoldReason = hr;
		} else if ("Resume".equalsIgnoreCase(actionType)) {
			existingModel.setJobStatus("Regular");
			existingModel.setHoldReason(null);
			auditHoldReason = null;
		}

		session.saveOrUpdate(existingModel);

		DeleteJobDetailModel auditLog = new DeleteJobDetailModel();
		auditLog.setJobDetailAutoId(existingModel.getJobDetailAutoId());
		auditLog.setJobId(existingModel.getJobId());
		auditLog.setDeleteRemark(trimmedRemark);
		auditLog.setJobDeleteUserId(actionUserId);
		auditLog.setDeleteDateTime(new Date());
		auditLog.setType(actionType);
		auditLog.setHoldReason(auditHoldReason);

		session.save(auditLog);
	}

	@Override
	@Transactional
	public boolean holdStatusByJobDetailAutoId(Integer jobDetailAutoId) {
		if (jobDetailAutoId == null) {
			return false;
		}

		// Checks [dbo].[DeleteJobDetail] for hold status on JobDetailAutoId
		String sql = "SELECT CASE WHEN EXISTS ( " + "    SELECT 1 FROM [dbo].[DeleteJobDetail] "
				+ "    WHERE JobDetailAutoId = :jobDetailAutoId " + "    AND LOWER(LTRIM(RTRIM(Type))) = 'hold' "
				+ ") THEN 1 ELSE 0 END";

		Object result = sessionFactory.getCurrentSession().createSQLQuery(sql)
				.setParameter("jobDetailAutoId", jobDetailAutoId).uniqueResult();

		if (result instanceof Number) {
			return ((Number) result).intValue() > 0;
		}
		return result != null && "1".equals(result.toString().trim());
	}

//	@Override
//	@Transactional
//	@SuppressWarnings("unchecked")
//	public List<JobProductionTrackingDTO> findProductionTrackingDetailsByJobDetailAutoId(Integer jobDetailAutoId) {
//		if (jobDetailAutoId == null) {
//			return java.util.Collections.emptyList();
//		}
//
//		String sql = "SELECT " + "pd.ProcessName AS processType, psdt.PlanDatetime AS taskCommenceDate, "
//				+ "psdt.PlanDatetime AS taskEndDate, psd.DoneDatetime AS actualStartDate, "
//				+ "psd.DoneDatetime AS actualEndDate,pd.JobDoneQuantity AS doneQty, pd.Wastage AS wastage, "
//				+ "pd.JobDoneQuantity AS totalDoneQty FROM ProcessDetail pd LEFT JOIN ProcessSubDetail psd "
//				+ "    ON pd.ProcessDetailAutoId = psd.ProcessDetailAutoId "
//				+ "   AND psd.JobDetailAutoId = :jobDetailAutoId LEFT JOIN PlanningSubDetail psdt "
//				+ "    ON pd.ProcessDetailAutoId = psdt.ProcessDetailAutoId "
//				+ "WHERE pd.JobDetailAutoId = :jobDetailAutoId ORDER BY psdt.PlanDatetime ASC";
//
//		List<Object[]> rows = sessionFactory.getCurrentSession().createSQLQuery(sql)
//				.setParameter("jobDetailAutoId", jobDetailAutoId).list();
//
//		java.util.Map<String, JobProductionTrackingDTO> groupedMap = new java.util.LinkedHashMap<>();
//
//		for (Object[] row : rows) {
//			String processType = row[0] != null ? row[0].toString().trim() : "";
//			if (processType.isEmpty()) {
//				continue;
//			}
//
//			Date commenceCandidate = toDate(row[1]);
//			Date endCandidate = toDate(row[2]);
//			Date actualStartCandidate = toDate(row[3]);
//			Date actualEndCandidate = toDate(row[4]);
//			Integer doneQty = toInt(row[5]) != null ? toInt(row[5]) : 0;
//			Integer wastage = toInt(row[6]) != null ? toInt(row[6]) : 0;
//			Integer totalDoneQty = toInt(row[7]) != null ? toInt(row[7]) : 0;
//
//			JobProductionTrackingDTO existing = groupedMap.get(processType);
//			if (existing == null) {
//				JobProductionTrackingDTO dto = new JobProductionTrackingDTO();
//				dto.setProcessType(processType);
//				dto.setTaskCommenceDate(commenceCandidate);
//				dto.setTaskEndDate(endCandidate);
//				dto.setActualStartDate(actualStartCandidate);
//				dto.setActualEndDate(actualEndCandidate);
//				dto.setDoneQty(doneQty);
//				dto.setWastage(wastage);
//				dto.setTotalDoneQty(totalDoneQty);
//				groupedMap.put(processType, dto);
//			} else {
//				if (commenceCandidate != null && (existing.getTaskCommenceDate() == null
//						|| commenceCandidate.before(existing.getTaskCommenceDate()))) {
//					existing.setTaskCommenceDate(commenceCandidate);
//				}
//				if (endCandidate != null
//						&& (existing.getTaskEndDate() == null || endCandidate.after(existing.getTaskEndDate()))) {
//					existing.setTaskEndDate(endCandidate);
//				}
//				if (actualStartCandidate != null && (existing.getActualStartDate() == null
//						|| actualStartCandidate.before(existing.getActualStartDate()))) {
//					existing.setActualStartDate(actualStartCandidate);
//				}
//				if (actualEndCandidate != null && (existing.getActualEndDate() == null
//						|| actualEndCandidate.after(existing.getActualEndDate()))) {
//					existing.setActualEndDate(actualEndCandidate);
//				}
//
//				existing.setDoneQty(doneQty);
//				existing.setWastage(wastage);
//				existing.setTotalDoneQty(totalDoneQty);
//			}
//		}
//
//		return new ArrayList<>(groupedMap.values());
//	}

	@Override
	@Transactional
	@SuppressWarnings("unchecked")
	public List<JobProductionTrackingDTO> findProductionTrackingDetailsByJobDetailAutoId(Integer jobDetailAutoId) {
		if (jobDetailAutoId == null) {
			return java.util.Collections.emptyList();
		}

		String sql = "SELECT pd.ProcessName, pd.JobDoneQuantity,planDates.TaskCommenceDate, planDates.TaskEndDate, "
				+ "actualDates.ActualStartDate, actualDates.ActualEndDate FROM JobDetail jd "
				+ "INNER JOIN ProcessDetail pd ON jd.JobDetailAutoId = pd.JobDetailAutoId "
				+ "OUTER APPLY ( SELECT MIN(psd.PlanDatetime) AS TaskCommenceDate, MAX(psd.PlanDatetime) AS TaskEndDate "
				+ "  FROM PlanningSubDetail psd WHERE psd.ProcessDetailAutoId = pd.ProcessDetailAutoId AND psd.PlanningIsDeleted = 0) planDates "
				+ "OUTER APPLY ( SELECT MIN(psub.DoneDateTime) AS ActualStartDate, MAX(psub.DoneDateTime) AS ActualEndDate "
				+ "  FROM ProcessSubDetail psub WHERE psub.ProcessDetailAutoId = pd.ProcessDetailAutoId ) actualDates "
				+ "WHERE jd.JobDetailAutoId = :jobDetailAutoId AND pd.IsDeleted = 0 ORDER BY pd.ProcessSerialNo";

		List<Object[]> rows = sessionFactory.getCurrentSession().createSQLQuery(sql)
				.setParameter("jobDetailAutoId", jobDetailAutoId).list();

		List<JobProductionTrackingDTO> resultList = new ArrayList<>();

		for (Object[] row : rows) {
			String processType = row[0] != null ? row[0].toString().trim() : "";
			if (processType.isEmpty()) {
				continue;
			}

			Integer doneQty = toInt(row[1]) != null ? toInt(row[1]) : 0;
			Date taskCommenceDate = toDate(row[2]);
			Date taskEndDate = toDate(row[3]);
			Date actualStartDate = toDate(row[4]);
			Date actualEndDate = toDate(row[5]);

			JobProductionTrackingDTO dto = new JobProductionTrackingDTO();
			dto.setProcessType(processType);
			dto.setDoneQty(doneQty);
			dto.setTotalDoneQty(doneQty);
			dto.setTaskCommenceDate(taskCommenceDate);
			dto.setTaskEndDate(taskEndDate);
			dto.setActualStartDate(actualStartDate);
			dto.setActualEndDate(actualEndDate);
			resultList.add(dto);
		}

		return resultList;
	}

	@Override
	@Transactional
	@SuppressWarnings({ "unchecked", "deprecation" })
	public List<DeleteJobDetailModel> findHoldStatusHistoryByJobDetailAutoId(Integer jobDetailAutoId) {
		if (jobDetailAutoId == null) {
			return java.util.Collections.emptyList();
		}

		Criteria criteria = sessionFactory.getCurrentSession().createCriteria(DeleteJobDetailModel.class);
		criteria.add(Restrictions.eq("jobDetailAutoId", jobDetailAutoId));
		criteria.addOrder(Order.asc("deleteDateTime"));
		criteria.addOrder(Order.asc("deleteJobAutoId"));
		return criteria.list();
	}

//	@Override
//	public void delete(Integer id) {
//		JobDetailModel student = findById(id);
//		if (student != null) {
//			sessionFactory.getCurrentSession().delete(student);
//		}
//	}

}