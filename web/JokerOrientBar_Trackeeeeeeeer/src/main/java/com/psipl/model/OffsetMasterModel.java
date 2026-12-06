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
@Table(name = "OffsetMaster")
public class OffsetMasterModel implements Serializable {

	private static final long serialVersionUID = -723583058586873479L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "OffsetMasterAutoId")
	private BigDecimal offsetMasterAutoId = null;

	@Column(name = "MachineName")
	private String machineName = null;

	@Column(name = "MachineType")
	private String machineType = null;

	@Column(name = "PaperType")
	private String paperType = null;

	@Column(name = "TotalCapacity")
	private BigDecimal totalCapacity = null;

	@Column(name = "ColourType")
	private String colourType = null;

	@Column(name = "IsDeleted")
	private Boolean isDeleted = null;

	@Column(name = "RoutineCapacity")
	private BigDecimal routineCapacity = null;

	@Column(name = "SpareCapacity")
	private BigDecimal spareCapacity = null;

	@Temporal(TemporalType.DATE)
	@Column(name = "FromDate")
	private Date fromDate = null;

	@Temporal(TemporalType.DATE)
	@Column(name = "ToDate")
	private Date toDate = null;

	@Column(name = "CapacityInsertUserId")
	private BigDecimal capacityInsertUserId = null;

	public BigDecimal getOffsetMasterAutoId() {
		return offsetMasterAutoId;
	}

	public void setOffsetMasterAutoId(BigDecimal offsetMasterAutoId) {
		this.offsetMasterAutoId = offsetMasterAutoId;
	}

	public String getMachineName() {
		return machineName;
	}

	public void setMachineName(String machineName) {
		this.machineName = machineName;
	}

	public String getMachineType() {
		return machineType;
	}

	public void setMachineType(String machineType) {
		this.machineType = machineType;
	}

	public String getPaperType() {
		return paperType;
	}

	public void setPaperType(String paperType) {
		this.paperType = paperType;
	}

	public BigDecimal getTotalCapacity() {
		return totalCapacity;
	}

	public void setTotalCapacity(BigDecimal totalCapacity) {
		this.totalCapacity = totalCapacity;
	}

	public String getColourType() {
		return colourType;
	}

	public void setColourType(String colourType) {
		this.colourType = colourType;
	}

	public Boolean getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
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

	public BigDecimal getCapacityInsertUserId() {
		return capacityInsertUserId;
	}

	public void setCapacityInsertUserId(BigDecimal capacityInsertUserId) {
		this.capacityInsertUserId = capacityInsertUserId;
	}
	
	
}