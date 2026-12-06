package com.psipl.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "JobDetail")
public class JobDetailModel implements Serializable {
	
	

	@Override
	public String toString() {
		return "JobDetailModel [jobDetailAutoId=" + jobDetailAutoId + ", jobId=" + jobId + ", requisitionSlipNo="
				+ requisitionSlipNo + ", entryDate=" + entryDate + ", salesId=" + salesId + ", clientID=" + clientID
				+ ", JobCategory=" + JobCategory + ", JobSubCategory=" + JobSubCategory + ", holdReason=" + holdReason
				+ ", UserId=" + UserId + ", quantity=" + quantity + ", inchargeId=" + inchargeId
				+ ", expectedDeliveyDate=" + expectedDeliveyDate + ", approvalDate=" + approvalDate
				+ ", approvalDocumentPath=" + approvalDocumentPath + ", isDeleted=" + isDeleted + ", jobStatus="
				+ jobStatus + ", jobGivenDateTime=" + jobGivenDateTime + ", jobGivenUserId=" + jobGivenUserId
				+ ", typeOfJob=" + typeOfJob + ", jobInstructionSheetNo=" + jobInstructionSheetNo
				+ ", approvalTypeFlag=" + approvalTypeFlag + ", partialDeliveryFlag=" + partialDeliveryFlag
				+ ", executedBy=" + executedBy + ", jobType=" + jobType + ", tenderTAT=" + tenderTAT + ", tatRemark="
				+ tatRemark + ", jobAddedDateTime=" + jobAddedDateTime + ", poNo=" + poNo + ", rejectionReprint="
				+ rejectionReprint + ", poQuantityFor=" + poQuantityFor + ", rejectionReason=" + rejectionReason
				+ ", sampleApprovedDate=" + sampleApprovedDate + ", clientName=" + clientName + ", jobCategoryName="
				+ jobCategoryName + ", subCategoryName=" + subCategoryName + ", processName=" + processName
				+ ", subProcessName=" + subProcessName + "]";
	}

	private static final long serialVersionUID = -723583058586873479L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "JobDetailAutoId")
	private Integer jobDetailAutoId = null;

	@Column(name = "JobId")
	private Integer jobId = null;

	@Column(name = "RequisitionSlipNo")
	private Integer requisitionSlipNo = null;

	@Column(name = "EntryDate")
	private Date entryDate = null;

//	@Column(name = "SalesId")
//	private Integer salesId = null;
	
	@ManyToOne
	@JoinColumn(name = "SalesId", nullable = true, updatable = true)	
	private UserModel salesId = null;
	

//	@Column(name = "ClientID")
	
	@ManyToOne
	@JoinColumn(name = "ClientID", nullable = true, updatable = true)	
	private ClientMasterModel clientID = null;

//	@Column(name = "JobCategory")
//	private Integer jobCategory = null;
	
	@ManyToOne
	@JoinColumn(name = "JobCategory", nullable = true, updatable = true)	
	private JobCategoryMasterModel JobCategory = null;

//	@Column(name = "JobSubCategory")
//	private Integer jobSubCategory = null;

	@ManyToOne
	@JoinColumn(name = "JobSubCategory", nullable = true, updatable = true)	
	private JobSubCategoryMasterModel JobSubCategory = null;

	@Column(name = "HoldReason")
	private String holdReason = null;
	
//	@ManyToOne
//	@JoinColumn(name = "HoldReason", nullable = true, updatable = true)	
//	private JobSubCategoryMasterModel HoldReason = null;
	
	@ManyToOne
	@JoinColumn(name = "UserId", nullable = true, updatable = true)	
	private UserModel UserId = null;

//	@Column(name = "UserId")
//	private String userId = null;
	
	@Column(name = "Quantity")
	private Integer quantity = null;

//	@Column(name = "InchargeId")
//	private Integer inchargeId = null;
	
	@ManyToOne
	@JoinColumn(name = "InchargeId", nullable = true, updatable = true)	
	private UserModel inchargeId = null;

	@Column(name = "ExpectedDeliveyDate")
	private Date expectedDeliveyDate = null;

	@Column(name = "ApprovalDate")
	private Date approvalDate = null;

	@Column(name = "ApprovalDocumentPath")
	private String approvalDocumentPath = null;

	@Column(name = "IsDeleted")
	private Boolean isDeleted = null;

	@Column(name = "JobStatus")
	private String jobStatus = null;

	@Column(name = "JobGivenDateTime")
	private Date jobGivenDateTime = null;

	@Column(name = "JobGivenUserId")
	private Integer jobGivenUserId = null;

	@Column(name = "TypeOfJob")
	private String typeOfJob = null;

	@Column(name = "JobInstructionSheetNo")
	private String jobInstructionSheetNo = null;

	@Column(name = "ApprovalTypeFlag")
	private Boolean approvalTypeFlag = null;

	@Column(name = "PartialDeliveryFlag")
	private Boolean partialDeliveryFlag = null;

	@Column(name = "ExecutedBy")
	private String executedBy = null;

	@Column(name = "JobType")
	private String jobType = null;

	@Column(name = "TenderTAT")
	private String tenderTAT = null;

	@Column(name = "TATRemark")
	private String tatRemark = null;

	@Column(name = "JobAddedDateTime")
	private Date jobAddedDateTime = null;

	@Column(name = "PONo")
	private String poNo = null;

	@Column(name = "RejectionReprint")
	private Boolean rejectionReprint = null;

	@Column(name = "POQuantityFor")
	private String poQuantityFor = null;

	@Column(name = "RejectionReason")
	private String rejectionReason = null;

	@Column(name = "SampleApprovedDate")
	private Date sampleApprovedDate = null;
	
	@Transient
    private String clientName;
    @Transient
    private String jobCategoryName;
    @Transient
    private String subCategoryName;
    @Transient
    private String processName;
    @Transient
    private String subProcessName;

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

	public Date getEntryDate() {
		return entryDate;
	}

	public void setEntryDate(Date entryDate) {
		this.entryDate = entryDate;
	}

	public UserModel getSalesId() {
		return salesId;
	}

	public void setSalesId(UserModel salesId) {
		this.salesId = salesId;
	}

	public ClientMasterModel getClientID() {
		return clientID;
	}

	public void setClientID(ClientMasterModel clientID) {
		this.clientID = clientID;
	}

	public JobCategoryMasterModel getJobCategory() {
		return JobCategory;
	}

	public void setJobCategory(JobCategoryMasterModel jobCategory) {
		JobCategory = jobCategory;
	}

	public JobSubCategoryMasterModel getJobSubCategory() {
		return JobSubCategory;
	}

	public void setJobSubCategory(JobSubCategoryMasterModel jobSubCategory) {
		JobSubCategory = jobSubCategory;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public UserModel getInchargeId() {
		return inchargeId;
	}

	public void setInchargeId(UserModel inchargeId) {
		this.inchargeId = inchargeId;
	}

	public Date getExpectedDeliveyDate() {
		return expectedDeliveyDate;
	}

	public void setExpectedDeliveyDate(Date expectedDeliveyDate) {
		this.expectedDeliveyDate = expectedDeliveyDate;
	}

	public Date getApprovalDate() {
		return approvalDate;
	}

	public void setApprovalDate(Date approvalDate) {
		this.approvalDate = approvalDate;
	}

	public String getApprovalDocumentPath() {
		return approvalDocumentPath;
	}

	public void setApprovalDocumentPath(String approvalDocumentPath) {
		this.approvalDocumentPath = approvalDocumentPath;
	}

	public Boolean getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

	public String getJobStatus() {
		return jobStatus;
	}

	public void setJobStatus(String jobStatus) {
		this.jobStatus = jobStatus;
	}

	public Date getJobGivenDateTime() {
		return jobGivenDateTime;
	}

	public void setJobGivenDateTime(Date jobGivenDateTime) {
		this.jobGivenDateTime = jobGivenDateTime;
	}

	public Integer getJobGivenUserId() {
		return jobGivenUserId;
	}

	public void setJobGivenUserId(Integer jobGivenUserId) {
		this.jobGivenUserId = jobGivenUserId;
	}

	public String getTypeOfJob() {
		return typeOfJob;
	}

	public void setTypeOfJob(String typeOfJob) {
		this.typeOfJob = typeOfJob;
	}

	public String getJobInstructionSheetNo() {
		return jobInstructionSheetNo;
	}

	public void setJobInstructionSheetNo(String jobInstructionSheetNo) {
		this.jobInstructionSheetNo = jobInstructionSheetNo;
	}

	public Boolean getApprovalTypeFlag() {
		return approvalTypeFlag;
	}

	public void setApprovalTypeFlag(Boolean approvalTypeFlag) {
		this.approvalTypeFlag = approvalTypeFlag;
	}

	public Boolean getPartialDeliveryFlag() {
		return partialDeliveryFlag;
	}

	public void setPartialDeliveryFlag(Boolean partialDeliveryFlag) {
		this.partialDeliveryFlag = partialDeliveryFlag;
	}

	public String getExecutedBy() {
		return executedBy;
	}

	public void setExecutedBy(String executedBy) {
		this.executedBy = executedBy;
	}

	public String getJobType() {
		return jobType;
	}

	public void setJobType(String jobType) {
		this.jobType = jobType;
	}

	public String getHoldReason() {
		return holdReason;
	}

	public void setHoldReason(String holdReason) {
		this.holdReason = holdReason;
	}

	public String getTenderTAT() {
		return tenderTAT;
	}

	public void setTenderTAT(String tenderTAT) {
		this.tenderTAT = tenderTAT;
	}

	public String getTatRemark() {
		return tatRemark;
	}

	public void setTatRemark(String tatRemark) {
		this.tatRemark = tatRemark;
	}

	public Date getJobAddedDateTime() {
		return jobAddedDateTime;
	}

	public void setJobAddedDateTime(Date jobAddedDateTime) {
		this.jobAddedDateTime = jobAddedDateTime;
	}

	public String getPoNo() {
		return poNo;
	}

	public void setPoNo(String poNo) {
		this.poNo = poNo;
	}

	public UserModel getUserId() {
		return UserId;
	}

	public void setUserId(UserModel userId) {
		UserId = userId;
	}

	public Boolean getRejectionReprint() {
		return rejectionReprint;
	}

	public void setRejectionReprint(Boolean rejectionReprint) {
		this.rejectionReprint = rejectionReprint;
	}

	public String getPoQuantityFor() {
		return poQuantityFor;
	}

	public void setPoQuantityFor(String poQuantityFor) {
		this.poQuantityFor = poQuantityFor;
	}

	public String getRejectionReason() {
		return rejectionReason;
	}

	public void setRejectionReason(String rejectionReason) {
		this.rejectionReason = rejectionReason;
	}

	public Date getSampleApprovedDate() {
		return sampleApprovedDate;
	}

	public void setSampleApprovedDate(Date sampleApprovedDate) {
		this.sampleApprovedDate = sampleApprovedDate;
	}

	public String getClientName() {
		return clientName;
	}

	public void setClientName(String clientName) {
		this.clientName = clientName;
	}

	public String getJobCategoryName() {
		return jobCategoryName;
	}

	public void setJobCategoryName(String jobCategoryName) {
		this.jobCategoryName = jobCategoryName;
	}

	public String getSubCategoryName() {
		return subCategoryName;
	}

	public void setSubCategoryName(String subCategoryName) {
		this.subCategoryName = subCategoryName;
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
	
	
}