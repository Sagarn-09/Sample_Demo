package com.psipl.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psipl.DTO.JobCategorySubcategoryDTO;
import com.psipl.bean.JobSubCategoryMasterBean;
import com.psipl.dao.JobCategoryDAO;
import com.psipl.model.JobCategoryMasterModel;

@Service
@Transactional
public class JobCategoryServiceImpl implements JobCategoryService {

	@Autowired
	private JobCategoryDAO jobCategoryDAO;

	@Override
	public List<JobCategoryMasterModel> getJobCategoryList() {
		return jobCategoryDAO.getJobCategoryList();

	}

	@Override
	public List<JobSubCategoryMasterBean> findSubCategoriesByCategoryId(Long categoryId) {
		return jobCategoryDAO.findSubCategoriesByCategoryId(categoryId);
	}

	@Override
	public List<JobCategorySubcategoryDTO> findJobCategorySubcategoryList() {
		return jobCategoryDAO.findJobCategorySubcategoryList();
	}

}
