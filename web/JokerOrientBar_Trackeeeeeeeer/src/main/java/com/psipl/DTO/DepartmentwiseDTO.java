package com.psipl.DTO;

import java.io.Serializable;

public class DepartmentwiseDTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long serialNo;
	private Integer planningSubDetailAutoId;
	private Integer jobDetailAutoId;
	private Integer jobId;
	private Integer requisitionSlipNo;

	private String jobCategoryName;
	private String jobSubCategory;
	private Integer quantity;
	private String clientName;
	private Integer planQuantity;

	private String planDate;
	private String myPlanDate;

	private String processName;
	private String subProcessName;
	private String machineName;

	public Long getSerialNo() {
		return serialNo;
	}

	public void setSerialNo(Long serialNo) {
		this.serialNo = serialNo;
	}

	public Integer getPlanningSubDetailAutoId() {
		return planningSubDetailAutoId;
	}

	public void setPlanningSubDetailAutoId(Integer planningSubDetailAutoId) {
		this.planningSubDetailAutoId = planningSubDetailAutoId;
	}

	public Integer getJobDetailAutoId() {
		return jobDetailAutoId;
	}

	public void setJobDetailAutoId(Integer jobDetailAutoId) {
		this.jobDetailAutoId = jobDetailAutoId;
	}

	public Integer getJobId() {
		return jobId;
	}

	public void setJobId(Integer jobId) {
		this.jobId = jobId;
	}

	public Integer getRequisitionSlipNo() {
		return requisitionSlipNo;
	}

	public void setRequisitionSlipNo(Integer requisitionSlipNo) {
		this.requisitionSlipNo = requisitionSlipNo;
	}

	public String getJobCategoryName() {
		return jobCategoryName;
	}

	public void setJobCategoryName(String jobCategoryName) {
		this.jobCategoryName = jobCategoryName;
	}

	public String getJobSubCategory() {
		return jobSubCategory;
	}

	public void setJobSubCategory(String jobSubCategory) {
		this.jobSubCategory = jobSubCategory;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public String getClientName() {
		return clientName;
	}

	public void setClientName(String clientName) {
		this.clientName = clientName;
	}

	public Integer getPlanQuantity() {
		return planQuantity;
	}

	public void setPlanQuantity(Integer planQuantity) {
		this.planQuantity = planQuantity;
	}

	public String getPlanDate() {
		return planDate;
	}

	public void setPlanDate(String planDate) {
		this.planDate = planDate;
	}

	public String getMyPlanDate() {
		return myPlanDate;
	}

	public void setMyPlanDate(String myPlanDate) {
		this.myPlanDate = myPlanDate;
	}

	public String getProcessName() {
		return processName;
	}

	public void setProcessName(String processName) {
		this.processName = processName;
	}

	public String getSubProcessName() {
		return subProcessName;
	}

	public void setSubProcessName(String subProcessName) {
		this.subProcessName = subProcessName;
	}

	public String getMachineName() {
		return machineName;
	}

	public void setMachineName(String machineName) {
		this.machineName = machineName;
	}

}