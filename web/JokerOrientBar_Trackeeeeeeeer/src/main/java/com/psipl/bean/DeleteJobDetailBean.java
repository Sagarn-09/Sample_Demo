package com.psipl.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.psipl.model.DeleteJobDetailModel;

public class DeleteJobDetailBean implements Serializable {
	private static final long serialVersionUID = -723583058586873479L;

	private Integer deleteJobAutoId = null;
	private Integer jobDetailAutoId = null;
	private Integer jobId = null;
	private String deleteRemark = null;
	private Integer jobDeleteUserId = null;
	private java.util.Date deleteDateTime = null;
	private String type = null;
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

	public static DeleteJobDetailModel prepareModel(DeleteJobDetailBean bean) {
		if (bean == null) {
			return null;
		}

		DeleteJobDetailModel model = new DeleteJobDetailModel();

		model.setDeleteJobAutoId(bean.getDeleteJobAutoId());
		model.setJobDetailAutoId(bean.getJobDetailAutoId());
		model.setJobId(bean.getJobId());
		model.setDeleteRemark(bean.getDeleteRemark());
		model.setJobDeleteUserId(bean.getJobDeleteUserId());
		model.setDeleteDateTime(bean.getDeleteDateTime());
		model.setType(bean.getType());
		model.setHoldReason(bean.getHoldReason());

		return model;
	}

	public static DeleteJobDetailBean prepareBean(DeleteJobDetailModel model) {
		if (model == null) {
			return null;
		}

		DeleteJobDetailBean bean = new DeleteJobDetailBean();

		bean.setDeleteJobAutoId(model.getDeleteJobAutoId());
		bean.setJobDetailAutoId(model.getJobDetailAutoId());
		bean.setJobId(model.getJobId());
		bean.setDeleteRemark(model.getDeleteRemark());
		bean.setJobDeleteUserId(model.getJobDeleteUserId());
		bean.setDeleteDateTime(model.getDeleteDateTime());
		bean.setType(model.getType());
		bean.setHoldReason(model.getHoldReason());

		return bean;
	}

	public static List<DeleteJobDetailBean> prepareListBean(List<DeleteJobDetailModel> listModel) {

		List<DeleteJobDetailBean> beans = null;

		if (listModel != null && !listModel.isEmpty()) {
			beans = new ArrayList<>();

			for (DeleteJobDetailModel model : listModel) {
				beans.add(prepareBean(model));
			}
		}

		return beans;
	}

	public static List<DeleteJobDetailModel> prepareListModel(List<DeleteJobDetailBean> beans) {

		List<DeleteJobDetailModel> listModel = null;

		if (beans != null && !beans.isEmpty()) {
			listModel = new ArrayList<>();

			for (DeleteJobDetailBean bean : beans) {
				listModel.add(prepareModel(bean));
			}
		}

		return listModel;
	}
}
