package com.psipl.bean;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.psipl.model.CapacityMasterModel;

public class CapacityMasterBean implements Serializable {

	private static final long serialVersionUID = -723583058586873479L;

	private BigDecimal capacityMasterAutoId = null;

	private String processName = null;

	private Date fromDate = null;

	private Date toDate = null;

	private BigDecimal totalCapacity = null;

	private BigDecimal routineCapacity = null;

	private BigDecimal spareCapacity = null;

	private BigDecimal processAutoId = null;

	private String subProcessName = null;

	private Boolean isDeleted = null;

	private BigDecimal capacityInsertUserId = null;

	public BigDecimal getCapacityMasterAutoId() {
		return capacityMasterAutoId;
	}

	public void setCapacityMasterAutoId(BigDecimal capacityMasterAutoId) {
		this.capacityMasterAutoId = capacityMasterAutoId;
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

	public static CapacityMasterBean prepareBean(CapacityMasterModel model) {

		if (model == null) {
			return null;
		}

		CapacityMasterBean bean = new CapacityMasterBean();

		bean.setCapacityMasterAutoId(model.getCapacityMasterAutoId());
		bean.setProcessName(model.getProcessName());
		bean.setFromDate(model.getFromDate());
		bean.setToDate(model.getToDate());
		bean.setTotalCapacity(model.getTotalCapacity());
		bean.setRoutineCapacity(model.getRoutineCapacity());
		bean.setSpareCapacity(model.getSpareCapacity());
		bean.setProcessAutoId(model.getProcessAutoId());
		bean.setSubProcessName(model.getSubProcessName());
		bean.setIsDeleted(model.getIsDeleted());
		bean.setCapacityInsertUserId(model.getCapacityInsertUserId());

		return bean;
	}

	public static CapacityMasterModel prepareModel(CapacityMasterBean bean) {

		if (bean == null) {
			return null;
		}

		CapacityMasterModel model = new CapacityMasterModel();

		model.setCapacityMasterAutoId(bean.getCapacityMasterAutoId());
		model.setProcessName(bean.getProcessName());
		model.setFromDate(bean.getFromDate());
		model.setToDate(bean.getToDate());
		model.setTotalCapacity(bean.getTotalCapacity());
		model.setRoutineCapacity(bean.getRoutineCapacity());
		model.setSpareCapacity(bean.getSpareCapacity());
		model.setProcessAutoId(bean.getProcessAutoId());
		model.setSubProcessName(bean.getSubProcessName());
		model.setIsDeleted(bean.getIsDeleted());
		model.setCapacityInsertUserId(bean.getCapacityInsertUserId());

		return model;
	}

	public static List<CapacityMasterBean> prepareListBean(List<CapacityMasterModel> listModel) {

		List<CapacityMasterBean> beans = null;

		if (listModel != null && !listModel.isEmpty()) {
			beans = new ArrayList<>();

			for (CapacityMasterModel model : listModel) {
				beans.add(prepareBean(model));
			}
		}

		return beans;
	}

	public static List<CapacityMasterModel> prepareListModel(List<CapacityMasterBean> beans) {

		List<CapacityMasterModel> listModel = null;

		if (beans != null && !beans.isEmpty()) {
			listModel = new ArrayList<>();

			for (CapacityMasterBean bean : beans) {
				listModel.add(prepareModel(bean));
			}
		}

		return listModel;
	}

}
