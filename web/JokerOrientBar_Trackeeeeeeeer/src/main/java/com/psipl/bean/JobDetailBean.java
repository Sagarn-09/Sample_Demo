package com.psipl.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.psipl.model.JobDetailModel;

public class JobDetailBean implements Serializable {
	private static final long serialVersionUID = -723583058586873479L;
	
	

	@Override
	public String toString() {
		return "JobDetailBean [jobDetailAutoId=" + jobDetailAutoId + ", jobId=" + jobId + ", requisitionSlipNo="
				+ requisitionSlipNo + ", entryDate=" + entryDate + ", salesId=" + salesId + ", clientID=" + clientID
				+ ", jobCategory=" + jobCategory + ", jobSubCategory=" + jobSubCategory + ", userId=" + userId
				+ ", quantity=" + quantity + ", inchargeId=" + inchargeId + ", expectedDeliveyDate="
				+ expectedDeliveyDate + ", approvalDate=" + approvalDate + ", approvalDocumentPath="
				+ approvalDocumentPath + ", isDeleted=" + isDeleted + ", jobStatus=" + jobStatus + ", jobGivenDateTime="
				+ jobGivenDateTime + ", jobGivenUserId=" + jobGivenUserId + ", typeOfJob=" + typeOfJob
				+ ", jobInstructionSheetNo=" + jobInstructionSheetNo + ", approvalTypeFlag=" + approvalTypeFlag
				+ ", partialDeliveryFlag=" + partialDeliveryFlag + ", executedBy=" + executedBy + ", jobType=" + jobType
				+ ", holdReason=" + holdReason + ", tenderTAT=" + tenderTAT + ", tatRemark=" + tatRemark
				+ ", jobAddedDateTime=" + jobAddedDateTime + ", poNo=" + poNo + ", rejectionReprint=" + rejectionReprint
				+ ", poQuantityFor=" + poQuantityFor + ", rejectionReason=" + rejectionReason + ", sampleApprovedDate="
				+ sampleApprovedDate + ", filterType=" + filterType + ", data=" + data + ", fromDate=" + fromDate
				+ ", toDate=" + toDate + ", approvalType=" + approvalType + ", statusFilter=" + statusFilter
				+ ", selectedProcess=" + selectedProcess + ", clientName=" + clientName + ", jobCategoryName="
				+ jobCategoryName + ", subCategoryName=" + subCategoryName + ", processName=" + processName
				+ ", subProcessName=" + subProcessName + ", pageNumber=" + pageNumber + "]";
	}

	private Integer jobDetailAutoId = null;
	private Integer jobId = null;
	private Integer requisitionSlipNo = null;
	private Date entryDate = null;
	private UserBean salesId = null;
	private ClientMasterBean clientID = null;
	private JobCategoryMasterBean jobCategory = null;
	private JobSubCategoryMasterBean jobSubCategory = null;	
	private UserBean userId = null;
	private Integer quantity = null;
	private UserBean inchargeId = null;
	private Date expectedDeliveyDate = null;

	private Date approvalDate = null;

	private String approvalDocumentPath = null;

	private Boolean isDeleted = null;

	private String jobStatus = null;

	private Date jobGivenDateTime = null;

	private Integer jobGivenUserId = null;

	private String typeOfJob = null;

	private String jobInstructionSheetNo = null;

	private Boolean approvalTypeFlag = null;

	private Boolean partialDeliveryFlag = null;

	private String executedBy = null;

	private String jobType = null;

	private String holdReason = null;

	private String tenderTAT = null;

	private String tatRemark = null;

	private Date jobAddedDateTime = null;

	private String poNo = null;

	private Boolean rejectionReprint = null;

	private String poQuantityFor = null;

	private String rejectionReason = null;

	private Date sampleApprovedDate = null;

	private String filterType = null;
	private String data = null;
	private Date fromDate = null;
	private Date toDate = null;

	private String approvalType;
	private String statusFilter; // All, Hold, Regular
	private String selectedProcess; // For Material Management

	private String clientName;
	private String jobCategoryName;
	private String subCategoryName;
	private String processName;
	private String subProcessName;

	private Integer pageNumber = 1;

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

	public UserBean getSalesId() {
		return salesId;
	}

	public void setSalesId(UserBean salesId) {
		this.salesId = salesId;
	}

	public ClientMasterBean getClientID() {
		return clientID;
	}

	public void setClientID(ClientMasterBean clientID) {
		this.clientID = clientID;
	}

	public JobCategoryMasterBean getJobCategory() {
		return jobCategory;
	}

	public void setJobCategory(JobCategoryMasterBean jobCategory) {
		this.jobCategory = jobCategory;
	}

	public JobSubCategoryMasterBean getJobSubCategory() {
		return jobSubCategory;
	}

	public void setJobSubCategory(JobSubCategoryMasterBean jobSubCategory) {
		this.jobSubCategory = jobSubCategory;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public UserBean getInchargeId() {
		return inchargeId;
	}

	public void setInchargeId(UserBean inchargeId) {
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

	public UserBean getUserId() {
		return userId;
	}

	public void setUserId(UserBean userId) {
		this.userId = userId;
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

	public String getFilterType() {
		return filterType;
	}

	public void setFilterType(String filterType) {
		this.filterType = filterType;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public Date getFromDate() {
		return fromDate;
	}

	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}

	public Date getToDate() {
		return toDate;
	}

	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}

	public Integer getPageNumber() {
		return pageNumber;
	}

	public void setPageNumber(Integer pageNumber) {
		this.pageNumber = pageNumber;
	}

	public String getApprovalType() {
		return approvalType;
	}

	public void setApprovalType(String approvalType) {
		this.approvalType = approvalType;
	}

	public String getStatusFilter() {
		return statusFilter;
	}

	public void setStatusFilter(String statusFilter) {
		this.statusFilter = statusFilter;
	}

	public String getSelectedProcess() {
		return selectedProcess;
	}

	public void setSelectedProcess(String selectedProcess) {
		this.selectedProcess = selectedProcess;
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

	public static JobDetailModel prepareModel(JobDetailBean bean) {
		if (bean == null) {
			return null;
		}

		JobDetailModel model = new JobDetailModel();
		model.setJobDetailAutoId(bean.getJobDetailAutoId());
		model.setJobId(bean.getJobId());
		model.setRequisitionSlipNo(bean.getRequisitionSlipNo());
		model.setEntryDate(bean.getEntryDate());
//		model.setSalesId(bean.getSalesId());

		if (bean.getSalesId() != null)
			model.setSalesId(UserBean.prepareModel(bean.getSalesId()));
		
		if (bean.getClientID() != null)
			model.setClientID(ClientMasterBean.prepareModel(bean.getClientID()));

		if (bean.getJobCategory() != null)
			model.setJobCategory(JobCategoryMasterBean.prepareModel(bean.getJobCategory()));

		if (bean.getJobSubCategory() != null)
			model.setJobSubCategory(JobSubCategoryMasterBean.prepareModel(bean.getJobSubCategory()));

		// model.setJobCategory(bean.getJobCategory());
		// model.setJobSubCategory(bean.getJobSubCategory());
		model.setQuantity(bean.getQuantity());
		//model.setInchargeId(bean.getInchargeId());
		if (bean.getInchargeId() != null)
			model.setInchargeId(UserBean.prepareModel(bean.getInchargeId()));
		model.setExpectedDeliveyDate(bean.getExpectedDeliveyDate());
		model.setApprovalDate(bean.getApprovalDate());
		model.setApprovalDocumentPath(bean.getApprovalDocumentPath());
		model.setIsDeleted(bean.getIsDeleted());
		model.setJobStatus(bean.getJobStatus());
		model.setJobGivenDateTime(bean.getJobGivenDateTime());
		model.setJobGivenUserId(bean.getJobGivenUserId());
		model.setTypeOfJob(bean.getTypeOfJob());
		model.setJobInstructionSheetNo(bean.getJobInstructionSheetNo());
		model.setApprovalTypeFlag(bean.getApprovalTypeFlag());
		model.setPartialDeliveryFlag(bean.getPartialDeliveryFlag());
		model.setExecutedBy(bean.getExecutedBy());
		model.setJobType(bean.getJobType());

//		if (bean.getHoldReason() != null)
//			model.setHoldReason(HoldReasonMasterBean.prepareModel(bean.getHoldReason()));

		 model.setHoldReason(bean.getHoldReason());
		model.setTenderTAT(bean.getTenderTAT());
		model.setTatRemark(bean.getTatRemark());
		model.setJobAddedDateTime(bean.getJobAddedDateTime());
		model.setPoNo(bean.getPoNo());
		
		if (bean.getUserId() != null)
			model.setUserId(UserBean.prepareModel(bean.getUserId()));
		
		//model.setUserId(bean.getUserId());
		model.setRejectionReprint(bean.getRejectionReprint());
		model.setPoQuantityFor(bean.getPoQuantityFor());
		model.setRejectionReason(bean.getRejectionReason());
		model.setSampleApprovedDate(bean.getSampleApprovedDate());

		return model;
	}

	public static JobDetailBean prepareBean(JobDetailModel model) {
		if (model == null) {
			return null;
		}

		JobDetailBean bean = new JobDetailBean();
		bean.setJobDetailAutoId(model.getJobDetailAutoId());
		bean.setJobId(model.getJobId());
		bean.setRequisitionSlipNo(model.getRequisitionSlipNo());
		bean.setEntryDate(model.getEntryDate());
//		bean.setSalesId(model.getSalesId());
		
		if (model.getSalesId() != null)
			bean.setSalesId(UserBean.prepareBean(model.getSalesId()));

		if (model.getClientID() != null)
			bean.setClientID(ClientMasterBean.prepareBean(model.getClientID()));

		if (model.getJobCategory() != null)
			bean.setJobCategory(JobCategoryMasterBean.prepareBean(model.getJobCategory()));

		if (model.getJobSubCategory() != null)
			bean.setJobSubCategory(JobSubCategoryMasterBean.prepareBean(model.getJobSubCategory()));

		// bean.setJobCategory(model.getJobCategory());
		// bean.setJobSubCategory(model.getJobSubCategory());
		bean.setQuantity(model.getQuantity());
		//bean.setInchargeId(model.getInchargeId());
		if (model.getInchargeId() != null)
			bean.setInchargeId(UserBean.prepareBean(model.getInchargeId()));

		bean.setExpectedDeliveyDate(model.getExpectedDeliveyDate());
		bean.setApprovalDate(model.getApprovalDate());
		bean.setApprovalDocumentPath(model.getApprovalDocumentPath());
		bean.setIsDeleted(model.getIsDeleted());
		bean.setJobStatus(model.getJobStatus());
		bean.setJobGivenDateTime(model.getJobGivenDateTime());
		bean.setJobGivenUserId(model.getJobGivenUserId());
		bean.setTypeOfJob(model.getTypeOfJob());
		bean.setJobInstructionSheetNo(model.getJobInstructionSheetNo());
		bean.setApprovalTypeFlag(model.getApprovalTypeFlag());
		bean.setPartialDeliveryFlag(model.getPartialDeliveryFlag());
		bean.setExecutedBy(model.getExecutedBy());
		bean.setJobType(model.getJobType());
		
//		if (model.getHoldReason() != null)
//			bean.setHoldReason(HoldReasonMasterBean.prepareBean(model.getHoldReason()));
		
		bean.setHoldReason(model.getHoldReason());
		bean.setTenderTAT(model.getTenderTAT());
		bean.setTatRemark(model.getTatRemark());
		bean.setJobAddedDateTime(model.getJobAddedDateTime());
		bean.setPoNo(model.getPoNo());
		
		if (model.getUserId() != null)
			bean.setUserId(UserBean.prepareBean(model.getUserId()));
		
		//bean.setUserId(model.getUserId());
		bean.setRejectionReprint(model.getRejectionReprint());
		bean.setPoQuantityFor(model.getPoQuantityFor());
		bean.setRejectionReason(model.getRejectionReason());
		bean.setSampleApprovedDate(model.getSampleApprovedDate());

		bean.setClientName(model.getClientName());
		bean.setJobCategoryName(model.getJobCategoryName());
		bean.setSubCategoryName(model.getSubCategoryName());

		return bean;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static List<JobDetailBean> prepareListBean(List<JobDetailModel> listModel) {
		List<JobDetailBean> beans = null;
		if (listModel != null && !listModel.isEmpty()) {
			beans = new ArrayList();
			for (JobDetailModel model : listModel) {
				beans.add(prepareBean(model));
			}
		}
		return beans;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static List<JobDetailModel> prepareListModel(List<JobDetailBean> beans) {
		List<JobDetailModel> listModel = null;
		if (beans != null && !beans.isEmpty()) {
			listModel = new ArrayList();
			for (JobDetailBean bean : beans) {
				listModel.add(prepareModel(bean));
			}
		}
		return listModel;
	}
}
