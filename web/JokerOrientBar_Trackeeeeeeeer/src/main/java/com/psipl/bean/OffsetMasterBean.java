package com.psipl.bean;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.psipl.model.OffsetMasterModel;

public class OffsetMasterBean implements Serializable {
	
	private static final long serialVersionUID = -723583058586873479L;
	
	private BigDecimal offsetMasterAutoId = null;

	private String machineName = null;

	private String machineType = null;

	private String paperType = null;

	private BigDecimal totalCapacity = null;

	private String colourType = null;

	private Boolean isDeleted = null;

	private BigDecimal routineCapacity = null;

	private BigDecimal spareCapacity = null;

	private Date fromDate = null;

	private Date toDate = null;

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
	
	public static OffsetMasterBean prepareBean(OffsetMasterModel model) {

		if (model == null) {
			return null;
		}

		OffsetMasterBean bean = new OffsetMasterBean();

		bean.setOffsetMasterAutoId(model.getOffsetMasterAutoId());
		bean.setMachineName(model.getMachineName());
		bean.setMachineType(model.getMachineType());
		bean.setPaperType(model.getPaperType());
		bean.setTotalCapacity(model.getTotalCapacity());
		bean.setColourType(model.getColourType());
		bean.setIsDeleted(model.getIsDeleted());
		bean.setRoutineCapacity(model.getRoutineCapacity());
		bean.setSpareCapacity(model.getSpareCapacity());
		bean.setFromDate(model.getFromDate());
		bean.setToDate(model.getToDate());
		bean.setCapacityInsertUserId(model.getCapacityInsertUserId());

		return bean;
	}

	public static OffsetMasterModel prepareModel(OffsetMasterBean bean) {

		if (bean == null) {
			return null;
		}

		OffsetMasterModel model = new OffsetMasterModel();

		model.setOffsetMasterAutoId(bean.getOffsetMasterAutoId());
		model.setMachineName(bean.getMachineName());
		model.setMachineType(bean.getMachineType());
		model.setPaperType(bean.getPaperType());
		model.setTotalCapacity(bean.getTotalCapacity());
		model.setColourType(bean.getColourType());
		model.setIsDeleted(bean.getIsDeleted());
		model.setRoutineCapacity(bean.getRoutineCapacity());
		model.setSpareCapacity(bean.getSpareCapacity());
		model.setFromDate(bean.getFromDate());
		model.setToDate(bean.getToDate());
		model.setCapacityInsertUserId(bean.getCapacityInsertUserId());

		return model;
	}

	public static List<OffsetMasterBean> prepareListBean(List<OffsetMasterModel> listModel) {

		List<OffsetMasterBean> beans = null;

		if (listModel != null && !listModel.isEmpty()) {
			beans = new ArrayList<>();

			for (OffsetMasterModel model : listModel) {
				beans.add(prepareBean(model));
			}
		}

		return beans;
	}

	public static List<OffsetMasterModel> prepareListModel(List<OffsetMasterBean> beans) {

		List<OffsetMasterModel> listModel = null;

		if (beans != null && !beans.isEmpty()) {
			listModel = new ArrayList<>();

			for (OffsetMasterBean bean : beans) {
				listModel.add(prepareModel(bean));
			}
		}

		return listModel;
	}

	
}
