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
@Table(name = "ProcessSubDetail")
public class ProcessSubDetailModel implements Serializable {

	private static final long serialVersionUID = -723583058586873479L;
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ProcessSubDetailAutoId")
    private Integer processSubDetailAutoId = null; // ONLY this should be @Id

    @Column(name = "JobDetailAutoId")
    private Integer jobDetailAutoId = null; // This must NOT have @Id! It's just a regular column.
    
    @Column(name = "ProcessDetailAutoId")
    private Integer processDetailAutoId = null;
    
    @Column(name = "ProcessMasterAutoId")
    private Integer processMasterAutoId = null;

    @Column(name = "JobQuantity")
    private Integer jobQuantity = null;

    @Column(name = "ProcessName", length = 70)
    private String processName = null;

    @Column(name = "DoneQuantity")
    private Integer doneQuantity = null;

    @Column(name = "BalanceQuantity")
    private Integer balanceQuantity = null;

    @Column(name = "DoneDatetime")
    private Date doneDatetime = null;

    @Column(name = "JobDoneUserId")
    private Integer jobDoneUserId = null;

    @Column(name = "DelayReason", length = 500)
    private String delayReason = null;

    @Column(name = "AddDateTime")
    private Date addDateTime = null;

    @Column(name = "SubProcessName", length = 50)
    private String subProcessName = null;

    @Column(name = "Remark", length = 5000)
    private String remark = null;

    @Column(name = "MachineName", length = 50)
    private String machineName = null;

    @Column(name = "PlanningSubDetailAutoId")
    private Integer planningSubDetailAutoId = null;

    @Column(name = "ProcessIsDeleted")
    private Boolean processIsDeleted = null;

    @Column(name = "Wastage")
    private Integer wastage = null;

	public Integer getProcessSubDetailAutoId() {
		return processSubDetailAutoId;
	}

	public void setProcessSubDetailAutoId(Integer processSubDetailAutoId) {
		this.processSubDetailAutoId = processSubDetailAutoId;
	}

	public Integer getProcessDetailAutoId() {
		return processDetailAutoId;
	}

	public void setProcessDetailAutoId(Integer processDetailAutoId) {
		this.processDetailAutoId = processDetailAutoId;
	}

	public Integer getJobDetailAutoId() {
		return jobDetailAutoId;
	}

	public void setJobDetailAutoId(Integer jobDetailAutoId) {
		this.jobDetailAutoId = jobDetailAutoId;
	}

	public Integer getProcessMasterAutoId() {
		return processMasterAutoId;
	}

	public void setProcessMasterAutoId(Integer processMasterAutoId) {
		this.processMasterAutoId = processMasterAutoId;
	}

	public Integer getJobQuantity() {
		return jobQuantity;
	}

	public void setJobQuantity(Integer jobQuantity) {
		this.jobQuantity = jobQuantity;
	}

	public String getProcessName() {
		return processName;
	}

	public void setProcessName(String processName) {
		this.processName = processName;
	}

	public Integer getDoneQuantity() {
		return doneQuantity;
	}

	public void setDoneQuantity(Integer doneQuantity) {
		this.doneQuantity = doneQuantity;
	}

	public Integer getBalanceQuantity() {
		return balanceQuantity;
	}

	public void setBalanceQuantity(Integer balanceQuantity) {
		this.balanceQuantity = balanceQuantity;
	}

	public Date getDoneDatetime() {
		return doneDatetime;
	}

	public void setDoneDatetime(Date doneDatetime) {
		this.doneDatetime = doneDatetime;
	}

	public Integer getJobDoneUserId() {
		return jobDoneUserId;
	}

	public void setJobDoneUserId(Integer jobDoneUserId) {
		this.jobDoneUserId = jobDoneUserId;
	}

	public String getDelayReason() {
		return delayReason;
	}

	public void setDelayReason(String delayReason) {
		this.delayReason = delayReason;
	}

	public Date getAddDateTime() {
		return addDateTime;
	}

	public void setAddDateTime(Date addDateTime) {
		this.addDateTime = addDateTime;
	}

	public String getSubProcessName() {
		return subProcessName;
	}

	public void setSubProcessName(String subProcessName) {
		this.subProcessName = subProcessName;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getMachineName() {
		return machineName;
	}

	public void setMachineName(String machineName) {
		this.machineName = machineName;
	}

	public Integer getPlanningSubDetailAutoId() {
		return planningSubDetailAutoId;
	}

	public void setPlanningSubDetailAutoId(Integer planningSubDetailAutoId) {
		this.planningSubDetailAutoId = planningSubDetailAutoId;
	}

	public Boolean getProcessIsDeleted() {
		return processIsDeleted;
	}

	public void setProcessIsDeleted(Boolean processIsDeleted) {
		this.processIsDeleted = processIsDeleted;
	}

	public Integer getWastage() {
		return wastage;
	}

	public void setWastage(Integer wastage) {
		this.wastage = wastage;
	}

    
}