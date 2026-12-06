package com.psipl.DTO;

import java.io.Serializable;
import java.util.Date;

public class JobProductionTrackingDTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String processType;
	private Date taskCommenceDate;
	private Date taskEndDate;
	private Date actualStartDate;
	private Date actualEndDate;
	private Integer doneQty;
	private Integer wastage;
	private Integer totalDoneQty;

	public String getProcessType() {
		return processType;
	}

	public void setProcessType(String processType) {
		this.processType = processType;
	}

	public Date getTaskCommenceDate() {
		return taskCommenceDate;
	}

	public void setTaskCommenceDate(Date taskCommenceDate) {
		this.taskCommenceDate = taskCommenceDate;
	}

	public Date getTaskEndDate() {
		return taskEndDate;
	}

	public void setTaskEndDate(Date taskEndDate) {
		this.taskEndDate = taskEndDate;
	}

	public Date getActualStartDate() {
		return actualStartDate;
	}

	public void setActualStartDate(Date actualStartDate) {
		this.actualStartDate = actualStartDate;
	}

	public Date getActualEndDate() {
		return actualEndDate;
	}

	public void setActualEndDate(Date actualEndDate) {
		this.actualEndDate = actualEndDate;
	}

	public Integer getDoneQty() {
		return doneQty;
	}

	public void setDoneQty(Integer doneQty) {
		this.doneQty = doneQty;
	}

	public Integer getWastage() {
		return wastage;
	}

	public void setWastage(Integer wastage) {
		this.wastage = wastage;
	}

	public Integer getTotalDoneQty() {
		return totalDoneQty;
	}

	public void setTotalDoneQty(Integer totalDoneQty) {
		this.totalDoneQty = totalDoneQty;
	}

}