package com.psipl.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.psipl.model.ProcessDetailModel;

public class ProcessDetailBean implements Serializable {
	private static final long serialVersionUID = -723583058586873479L;

	private Integer processDetailAutoId = null;
	private String processName = null;
	private Integer jobDetailAutoId = null;
	private Integer jobQuantity = null;
	private Integer jobDoneQuantity = null;
	private Integer jobBalanceQuantity = null;
	private Integer processAutoId = null;
	private Integer processSerialNo = null;
	private Date planDate = null;
	private String processStatus = null;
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

	public static ProcessDetailModel prepareModel(ProcessDetailBean bean) {
		if (bean == null) {
			return null;
		}

		ProcessDetailModel model = new ProcessDetailModel();

		model.setProcessDetailAutoId(bean.getProcessDetailAutoId());
		model.setProcessName(bean.getProcessName());
		model.setJobDetailAutoId(bean.getJobDetailAutoId());
		model.setJobQuantity(bean.getJobQuantity());
		model.setJobDoneQuantity(bean.getJobDoneQuantity());
		model.setJobBalanceQuantity(bean.getJobBalanceQuantity());
		model.setProcessAutoId(bean.getProcessAutoId());
		model.setProcessSerialNo(bean.getProcessSerialNo());
		model.setPlanDate(bean.getPlanDate());
		model.setProcessStatus(bean.getProcessStatus());
		model.setIsDeleted(bean.getIsDeleted());

		return model;
	}

	public static ProcessDetailBean prepareBean(ProcessDetailModel model) {
		if (model == null) {
			return null;
		}

		ProcessDetailBean bean = new ProcessDetailBean();

		bean.setProcessDetailAutoId(model.getProcessDetailAutoId());
		bean.setProcessName(model.getProcessName());
		bean.setJobDetailAutoId(model.getJobDetailAutoId());
		bean.setJobQuantity(model.getJobQuantity());
		bean.setJobDoneQuantity(model.getJobDoneQuantity());
		bean.setJobBalanceQuantity(model.getJobBalanceQuantity());
		bean.setProcessAutoId(model.getProcessAutoId());
		bean.setProcessSerialNo(model.getProcessSerialNo());
		bean.setPlanDate(model.getPlanDate());
		bean.setProcessStatus(model.getProcessStatus());
		bean.setIsDeleted(model.getIsDeleted());

		return bean;
	}

	public static List<ProcessDetailBean> prepareListBean(List<ProcessDetailModel> listModel) {

		List<ProcessDetailBean> beans = null;

		if (listModel != null && !listModel.isEmpty()) {
			beans = new ArrayList<ProcessDetailBean>();

			for (ProcessDetailModel model : listModel) {
				beans.add(prepareBean(model));
			}
		}

		return beans;
	}

	public static List<ProcessDetailModel> prepareListModel(List<ProcessDetailBean> beans) {

		List<ProcessDetailModel> listModel = null;

		if (beans != null && !beans.isEmpty()) {
			listModel = new ArrayList<ProcessDetailModel>();

			for (ProcessDetailBean bean : beans) {
				listModel.add(prepareModel(bean));
			}
		}

		return listModel;
	}
}
