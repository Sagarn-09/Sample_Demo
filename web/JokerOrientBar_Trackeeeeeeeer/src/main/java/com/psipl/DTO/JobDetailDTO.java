package com.psipl.DTO;

import java.io.Serializable;
import java.util.Date;

public class JobDetailDTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long serialNo;
	private Integer jobDetailAutoId;
	private Integer jobId;
	private Integer requisitionSlipNo;
	private String salesUserName;
	private String inchargeUserName;
	private String jobCategoryName;
	private String subCategory;
	private Integer quantity;
	private Date jobGivenDateTime;
	private Date expectedDeliveyDate;
	private String jobGivenUserName;
	private String jobStatus; // Maps to ComputedJobStatus
	private String clientName;
	private Integer approvalTypeFlag;
	private String holdReason;
	private String rowStyle; // For row color coding


	public Long getSerialNo() {
		return serialNo;
	}

	public void setSerialNo(Long serialNo) {
		this.serialNo = serialNo;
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

	public String getSalesUserName() {
		return salesUserName;
	}

	public void setSalesUserName(String salesUserName) {
		this.salesUserName = salesUserName;
	}

	public String getInchargeUserName() {
		return inchargeUserName;
	}

	public void setInchargeUserName(String inchargeUserName) {
		this.inchargeUserName = inchargeUserName;
	}

	public String getJobCategoryName() {
		return jobCategoryName;
	}

	public void setJobCategoryName(String jobCategoryName) {
		this.jobCategoryName = jobCategoryName;
	}

	public String getSubCategory() {
		return subCategory;
	}

	public void setSubCategory(String subCategory) {
		this.subCategory = subCategory;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Date getJobGivenDateTime() {
		return jobGivenDateTime;
	}

	public void setJobGivenDateTime(Date jobGivenDateTime) {
		this.jobGivenDateTime = jobGivenDateTime;
	}

	public Date getExpectedDeliveyDate() {
		return expectedDeliveyDate;
	}

	public void setExpectedDeliveyDate(Date expectedDeliveyDate) {
		this.expectedDeliveyDate = expectedDeliveyDate;
	}

	public String getJobGivenUserName() {
		return jobGivenUserName;
	}

	public void setJobGivenUserName(String jobGivenUserName) {
		this.jobGivenUserName = jobGivenUserName;
	}

	public String getJobStatus() {
		return jobStatus;
	}

	public void setJobStatus(String jobStatus) {
		this.jobStatus = jobStatus;
	}

	public String getClientName() {
		return clientName;
	}

	public void setClientName(String clientName) {
		this.clientName = clientName;
	}

	public Integer getApprovalTypeFlag() {
		return approvalTypeFlag;
	}

	public void setApprovalTypeFlag(Integer approvalTypeFlag) {
		this.approvalTypeFlag = approvalTypeFlag;
	}

	public String getHoldReason() {
		return holdReason;
	}

	public void setHoldReason(String holdReason) {
		this.holdReason = holdReason;
	}

	public String getRowStyle() {
		return rowStyle;
	}

	public void setRowStyle(String rowStyle) {
		this.rowStyle = rowStyle;
	}


}