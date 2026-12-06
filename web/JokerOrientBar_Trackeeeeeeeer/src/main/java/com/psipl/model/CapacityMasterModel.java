package com.psipl.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "CapacityMaster")
public class CapacityMasterModel implements Serializable {

	private static final long serialVersionUID = -723583058586873479L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "CapacityMasterAutoId")
	private BigDecimal capacityMasterAutoId = null;

	@Column(name = "ProcessName")
	private String processName = null;

	@Temporal(TemporalType.DATE)
	@Column(name = "FromDate")
	private Date fromDate = null;

	@Temporal(TemporalType.DATE)
	@Column(name = "ToDate")
	private Date toDate = null;

	@Column(name = "TotalCapacity")
	private BigDecimal totalCapacity = null;

	@Column(name = "RoutineCapacity")
	private BigDecimal routineCapacity = null;

	@Column(name = "SpareCapacity")
	private BigDecimal spareCapacity = null;

	@Column(name = "ProcessAutoId")
	private BigDecimal processAutoId = null;

	@Column(name = "SubProcessName")
	private String subProcessName = null;

	@Column(name = "IsDeleted")
	private Boolean isDeleted = null;

	@Column(name = "CapacityInsertUserId")
	private BigDecimal capacityInsertUserId = null;

	public BigDecimal getCapacityMasterAutoId() {
		return capacityMasterAutoId;
	}

	public String getProcessName() {
		return processName;
	}

	public void setProcessName(String processName) {
		this.processName = processName;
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

	public BigDecimal getTotalCapacity() {
		return totalCapacity;
	}

	public void setTotalCapacity(BigDecimal totalCapacity) {
		this.totalCapacity = totalCapacity;
	}

	public BigDecimal getRoutineCapacity() {
		return routineCapacity;
	}

	public void setRoutineCapacity(BigDecimal routineCapacity) {
		this.routineCapacity = routineCapacity;
	}

	public BigDecimal getSpareCapacity() {
		return spareCapacity;
	}

	public void setSpareCapacity(BigDecimal spareCapacity) {
		this.spareCapacity = spareCapacity;
	}

	public BigDecimal getProcessAutoId() {
		return processAutoId;
	}

	public void setProcessAutoId(BigDecimal processAutoId) {
		this.processAutoId = processAutoId;
	}

	public String getSubProcessName() {
		return subProcessName;
	}

	public void setSubProcessName(String subProcessName) {
		this.subProcessName = subProcessName;
	}

	public Boolean getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

	public BigDecimal getCapacityInsertUserId() {
		return capacityInsertUserId;
	}

	public void setCapacityInsertUserId(BigDecimal capacityInsertUserId) {
		this.capacityInsertUserId = capacityInsertUserId;
	}

	public void setCapacityMasterAutoId(BigDecimal capacityMasterAutoId) {
		this.capacityMasterAutoId = capacityMasterAutoId;
	}

	
	
}