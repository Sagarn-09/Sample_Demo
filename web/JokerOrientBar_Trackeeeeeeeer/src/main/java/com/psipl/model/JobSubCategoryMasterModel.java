package com.psipl.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "JobSubcategoryMaster")
public class JobSubCategoryMasterModel implements Serializable {
	
	

	@Override
	public String toString() {
		return "JobSubCategoryMasterModel [jobSubCategoryAutoId=" + jobSubCategoryAutoId + ", jobName=" + jobName
				+ ", jobCategoryAutoId=" + jobCategoryAutoId + ", jobType=" + jobType + "]";
	}

	private static final long serialVersionUID = -723583058586873479L;

	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "JobSubCategoryAutoId")
	    private Integer jobSubCategoryAutoId = null;

	    @Column(name = "JobName")
	    private String jobName = null;

	    @Column(name = "JobCategoryAutoId")
	    private Integer jobCategoryAutoId = null;

	    @Column(name = "JobType")
	    private String jobType = null;

		public Integer getJobSubCategoryAutoId() {
			return jobSubCategoryAutoId;
		}

		public void setJobSubCategoryAutoId(Integer jobSubCategoryAutoId) {
			this.jobSubCategoryAutoId = jobSubCategoryAutoId;
		}

		public String getJobName() {
			return jobName;
		}

		public void setJobName(String jobName) {
			this.jobName = jobName;
		}

		public Integer getJobCategoryAutoId() {
			return jobCategoryAutoId;
		}

		public void setJobCategoryAutoId(Integer jobCategoryAutoId) {
			this.jobCategoryAutoId = jobCategoryAutoId;
		}

		public String getJobType() {
			return jobType;
		}

		public void setJobType(String jobType) {
			this.jobType = jobType;
		}

	
}