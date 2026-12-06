package com.psipl.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "ProcessDetail")
public class ProcessDetailModel implements Serializable {

	private static final long serialVersionUID = -723583058586873479L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ProcessDetailAutoId")
	private Integer processDetailAutoId = null;

	@Column(name = "ProcessName", length = 70)
	private String processName = null;

	@Column(name = "JobDetailAutoId")
	private Integer jobDetailAutoId = null;

	@Column(name = "JobQuantity")
	private Integer jobQuantity = null;

	@Column(name = "JobDoneQuantity")
	private Integer jobDoneQuantity = null;

	@Column(name = "JobBalanceQuantity")
	private Integer jobBalanceQuantity = null;

	@Column(name = "ProcessAutoId")
	private Integer processAutoId = null;

	@Column(name = "ProcessSerialNo")
	private Integer processSerialNo = null;

	@Column(name = "PlanDate")
	private Date planDate = null;

	@Column(name = "ProcessStatus", length = 50)
	private String processStatus = null;

	@Column(name = "IsDeleted")
	private Boolean isDeleted = null;

	public Integer getProcessDetailAutoId() {
		return processDetailAutoId;
	}

	public void setProcessDetailAutoId(Integer processDetailAutoId) {
		this.processDetailAutoId = processDetailAutoId;
	}

	public String getProcessName() {
		return processName;
	}

	public void setProcessName(String processName) {
		this.processName = processName;
	}

	public Integer getJobDetailAutoId() {
		return jobDetailAutoId;
	}

	public void setJobDetailAutoId(Integer jobDetailAutoId) {
		this.jobDetailAutoId = jobDetailAutoId;
	}

	public Integer getJobQuantity() {
		return jobQuantity;
	}

	public void setJobQuantity(Integer jobQuantity) {
		this.jobQuantity = jobQuantity;
	}

	public Integer getJobDoneQuantity() {
		return jobDoneQuantity;
	}

	public void setJobDoneQuantity(Integer jobDoneQuantity) {
		this.jobDoneQuantity = jobDoneQuantity;
	}

	public Integer getJobBalanceQuantity() {
		return jobBalanceQuantity;
	}

	public void setJobBalanceQuantity(Integer jobBalanceQuantity) {
		this.jobBalanceQuantity = jobBalanceQuantity;
	}

	public Integer getProcessAutoId() {
		return processAutoId;
	}

	public void setProcessAutoId(Integer processAutoId) {
		this.processAutoId = processAutoId;
	}

	public Integer getProcessSerialNo() {
		return processSerialNo;
	}

	public void setProcessSerialNo(Integer processSerialNo) {
		this.processSerialNo = processSerialNo;
	}

	public Date getPlanDate() {
		return planDate;
	}

	public void setPlanDate(Date planDate) {
		this.planDate = planDate;
	}

	public String getProcessStatus() {
		return processStatus;
	}

	public void setProcessStatus(String processStatus) {
		this.processStatus = processStatus;
	}

	public Boolean getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

}