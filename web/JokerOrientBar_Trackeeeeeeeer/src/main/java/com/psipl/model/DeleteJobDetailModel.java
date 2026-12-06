package com.psipl.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "DeleteJobDetail")
public class DeleteJobDetailModel implements Serializable {

	private static final long serialVersionUID = -723583058586873479L;
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "DeleteJobAutoId", nullable = false)
    private Integer deleteJobAutoId = null;

    @Column(name = "JobDetailAutoId", nullable = true)
    private Integer jobDetailAutoId = null;

    @Column(name = "JobId", nullable = true)
    private Integer jobId = null;

    @Column(name = "DeleteRemark", length = 500, nullable = true)
    private String deleteRemark = null;

    @Column(name = "JobDeleteUserId", nullable = true)
    private Integer jobDeleteUserId = null;

    @Column(name = "DeleteDateTime", nullable = true)
    private java.util.Date deleteDateTime = null;

    @Column(name = "Type", length = 50, nullable = true)
    private String type = null;

    @Column(name = "HoldReason", length = 100, nullable = true)
    private String holdReason = null;

	public Integer getDeleteJobAutoId() {
		return deleteJobAutoId;
	}

	public void setDeleteJobAutoId(Integer deleteJobAutoId) {
		this.deleteJobAutoId = deleteJobAutoId;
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

	public String getDeleteRemark() {
		return deleteRemark;
	}

	public void setDeleteRemark(String deleteRemark) {
		this.deleteRemark = deleteRemark;
	}

	public Integer getJobDeleteUserId() {
		return jobDeleteUserId;
	}

	public void setJobDeleteUserId(Integer jobDeleteUserId) {
		this.jobDeleteUserId = jobDeleteUserId;
	}

	public java.util.Date getDeleteDateTime() {
		return deleteDateTime;
	}

	public void setDeleteDateTime(java.util.Date deleteDateTime) {
		this.deleteDateTime = deleteDateTime;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getHoldReason() {
		return holdReason;
	}

	public void setHoldReason(String holdReason) {
		this.holdReason = holdReason;
	}

}