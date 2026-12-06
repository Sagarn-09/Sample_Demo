package com.psipl.dao;

import java.util.List;

import com.psipl.DTO.JobCategorySubcategoryDTO;
import com.psipl.bean.JobSubCategoryMasterBean;
import com.psipl.model.JobCategoryMasterModel;

public interface JobCategoryDAO {

	public List<JobCategoryMasterModel> getJobCategoryList();

	public List<JobSubCategoryMasterBean> findSubCategoriesByCategoryId(Long categoryId);

	public List<JobCategorySubcategoryDTO> findJobCategorySubcategoryList();
}
