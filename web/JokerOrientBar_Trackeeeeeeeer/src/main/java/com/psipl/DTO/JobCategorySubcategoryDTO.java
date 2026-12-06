package com.psipl.DTO;

import java.io.Serializable;

public class JobCategorySubcategoryDTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private Integer jobCategoryMasterAutoId;
	private String jobCategoryName;
	private Integer jobSubCategoryAutoId;
	private Integer jobCategoryAutoId;
	private String jobSubCategoryName;

	public Integer getJobCategoryMasterAutoId() {
		return jobCategoryMasterAutoId;
	}

	public void setJobCategoryMasterAutoId(Integer jobCategoryMasterAutoId) {
		this.jobCategoryMasterAutoId = jobCategoryMasterAutoId;
	}

	public String getJobCategoryName() {
		return jobCategoryName;
	}

	public void setJobCategoryName(String jobCategoryName) {
		this.jobCategoryName = jobCategoryName;
	}

	public Integer getJobSubCategoryAutoId() {
		return jobSubCategoryAutoId;
	}

	public void setJobSubCategoryAutoId(Integer jobSubCategoryAutoId) {
		this.jobSubCategoryAutoId = jobSubCategoryAutoId;
	}

	public Integer getJobCategoryAutoId() {
		return jobCategoryAutoId;
	}

	public void setJobCategoryAutoId(Integer jobCategoryAutoId) {
		this.jobCategoryAutoId = jobCategoryAutoId;
	}

	public String getJobSubCategoryName() {
		return jobSubCategoryName;
	}

	public void setJobSubCategoryName(String jobSubCategoryName) {
		this.jobSubCategoryName = jobSubCategoryName;
	}

}