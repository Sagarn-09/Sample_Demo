package com.psipl.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.SQLQuery;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.psipl.DTO.JobCategorySubcategoryDTO;
import com.psipl.bean.JobSubCategoryMasterBean;
import com.psipl.model.JobCategoryMasterModel;

@Repository
public class JobCategoryDAOImpl implements JobCategoryDAO {

	@Autowired
	private SessionFactory sessionFactory;

	@Override
	@SuppressWarnings({ "unchecked", "deprecation" })
	public List<JobCategoryMasterModel> getJobCategoryList() {
		return sessionFactory.getCurrentSession().createCriteria(JobCategoryMasterModel.class).list();
	}

	@Override
	public List<JobSubCategoryMasterBean> findSubCategoriesByCategoryId(Long categoryId) {
		String sql = "SELECT CAST(JobSubCategoryAutoId AS INT) AS jobSubCategoryAutoId, " + "JobName AS jobName, "
				+ "CAST(JobCategoryAutoId AS INT) AS jobCategoryAutoId " + "FROM [dbo].[JobSubcategoryMaster] "
				+ "WHERE JobCategoryAutoId = :categoryId " + "ORDER BY JobName";

		return sessionFactory.getCurrentSession().createSQLQuery(sql).setParameter("categoryId", categoryId)
				.setResultTransformer(org.hibernate.transform.Transformers.aliasToBean(JobSubCategoryMasterBean.class))
				.list();
	}

	private static final String SQL = "SELECT " + "jcm.JobCategoryMasterAutoId, "
			+ "jcm.JobCategoryName AS jobCategoryName, " + "jscm.JobSubCategoryAutoId, " + "jscm.JobCategoryAutoId, "
			+ "jscm.JobName AS jobSubCategoryName " + "FROM dbo.JobSubcategoryMaster jscm "
			+ "INNER JOIN dbo.JobCategoryMaster jcm " + "ON jscm.JobCategoryAutoId = jcm.JobCategoryMasterAutoId "
			+ "ORDER BY jcm.JobCategoryName, jscm.JobName";

	@Override
	@SuppressWarnings("unchecked")
	public List<JobCategorySubcategoryDTO> findJobCategorySubcategoryList() {
		List<JobCategorySubcategoryDTO> resultList = new ArrayList<JobCategorySubcategoryDTO>();

		SQLQuery query = sessionFactory.getCurrentSession().createSQLQuery(SQL);
		List<Object[]> rows = query.list();

		for (Object[] row : rows) {
			JobCategorySubcategoryDTO dto = new JobCategorySubcategoryDTO();
			dto.setJobCategoryMasterAutoId(toInteger(row[0]));
			dto.setJobCategoryName(toStringValue(row[1]));
			dto.setJobSubCategoryAutoId(toInteger(row[2]));
			dto.setJobCategoryAutoId(toInteger(row[3]));
			dto.setJobSubCategoryName(toStringValue(row[4]));
			resultList.add(dto);
		}

		return resultList;
	}

	private Integer toInteger(Object value) {
		if (value == null) {
			return null;
		}
		if (value instanceof Number) {
			return ((Number) value).intValue();
		}
		try {
			return Integer.parseInt(value.toString().trim());
		} catch (NumberFormatException e) {
			return null;
		}
	}

	private String toStringValue(Object value) {
		return value == null ? null : value.toString();
	}

}
