package com.psipl.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "JobCategoryMaster")
public class JobCategoryMasterModel implements Serializable {
	
	

	@Override
	public String toString() {
		return "JobCategoryMasterModel [jobCategoryMasterAutoId=" + jobCategoryMasterAutoId + ", jobCategoryName="
				+ jobCategoryName + "]";
	}

	private static final long serialVersionUID = -723583058586873479L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "JobCategoryMasterAutoId")
	private Integer jobCategoryMasterAutoId = null;

	@Column(name = "JobCategoryName")
	private String jobCategoryName = null;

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

}