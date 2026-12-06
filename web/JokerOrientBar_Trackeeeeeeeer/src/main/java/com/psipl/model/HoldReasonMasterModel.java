package com.psipl.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HoldReasonMaster")
public class HoldReasonMasterModel implements Serializable {

	private static final long serialVersionUID = -723583058586873479L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "HoldRreasonAutoId", nullable = false)
	private Integer holdReasonAutoId = null;

	@Column(name = "HoldReason", length = 500, nullable = true)
	private String holdReason = null;

	@Column(name = "IsDeleted", nullable = true)
	private Boolean isDeleted = null;

	public Integer getHoldReasonAutoId() {
		return holdReasonAutoId;
	}

	public void setHoldReasonAutoId(Integer holdReasonAutoId) {
		this.holdReasonAutoId = holdReasonAutoId;
	}

	public String getHoldReason() {
		return holdReason;
	}

	public void setHoldReason(String holdReason) {
		this.holdReason = holdReason;
	}

	public Boolean getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

}