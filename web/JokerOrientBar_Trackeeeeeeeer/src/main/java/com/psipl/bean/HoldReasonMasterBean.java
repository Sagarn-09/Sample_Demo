package com.psipl.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.psipl.model.HoldReasonMasterModel;

public class HoldReasonMasterBean implements Serializable {
	private static final long serialVersionUID = -723583058586873479L;

	private Integer holdReasonAutoId = null;
	private String holdReason = null;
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

	public static HoldReasonMasterModel prepareModel(HoldReasonMasterBean bean) {
		if (bean == null) {
			return null;
		}

		HoldReasonMasterModel model = new HoldReasonMasterModel();

		model.setHoldReasonAutoId(bean.getHoldReasonAutoId());
		model.setHoldReason(bean.getHoldReason());
		model.setIsDeleted(bean.getIsDeleted());

		return model;
	}

	public static HoldReasonMasterBean prepareBean(HoldReasonMasterModel model) {
		if (model == null) {
			return null;
		}

		HoldReasonMasterBean bean = new HoldReasonMasterBean();

		bean.setHoldReasonAutoId(model.getHoldReasonAutoId());
		bean.setHoldReason(model.getHoldReason());
		bean.setIsDeleted(model.getIsDeleted());

		return bean;
	}

	public static List<HoldReasonMasterBean> prepareListBean(List<HoldReasonMasterModel> listModel) {

		List<HoldReasonMasterBean> beans = null;

		if (listModel != null && !listModel.isEmpty()) {
			beans = new ArrayList<>();

			for (HoldReasonMasterModel model : listModel) {
				beans.add(prepareBean(model));
			}
		}

		return beans;
	}

	public static List<HoldReasonMasterModel> prepareListModel(List<HoldReasonMasterBean> beans) {

		List<HoldReasonMasterModel> listModel = null;

		if (beans != null && !beans.isEmpty()) {
			listModel = new ArrayList<>();

			for (HoldReasonMasterBean bean : beans) {
				listModel.add(prepareModel(bean));
			}
		}

		return listModel;
	}
}
