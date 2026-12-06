package com.psipl.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.psipl.model.SecurityFeaturesModel;

public class SecurityFeaturesBean implements Serializable {
	private static final long serialVersionUID = -723583058586873479L;

	private Long securityFeaturesAutoId = null;
	private String securityFeaturesName = null;
	private String securityFeaturesType = null;

	public Long getSecurityFeaturesAutoId() {
		return securityFeaturesAutoId;
	}

	public void setSecurityFeaturesAutoId(Long securityFeaturesAutoId) {
		this.securityFeaturesAutoId = securityFeaturesAutoId;
	}

	public String getSecurityFeaturesName() {
		return securityFeaturesName;
	}

	public void setSecurityFeaturesName(String securityFeaturesName) {
		this.securityFeaturesName = securityFeaturesName;
	}

	public String getSecurityFeaturesType() {
		return securityFeaturesType;
	}

	public void setSecurityFeaturesType(String securityFeaturesType) {
		this.securityFeaturesType = securityFeaturesType;
	}

	public static SecurityFeaturesModel prepareModel(SecurityFeaturesBean bean) {

		if (bean == null) {
			return null;
		}

		SecurityFeaturesModel model = new SecurityFeaturesModel();

		model.setSecurityFeaturesAutoId(bean.getSecurityFeaturesAutoId());
		model.setSecurityFeaturesName(bean.getSecurityFeaturesName());
		model.setSecurityFeaturesType(bean.getSecurityFeaturesType());

		return model;
	}

	public static SecurityFeaturesBean prepareBean(SecurityFeaturesModel model) {

		if (model == null) {
			return null;
		}

		SecurityFeaturesBean bean = new SecurityFeaturesBean();

		bean.setSecurityFeaturesAutoId(model.getSecurityFeaturesAutoId());
		bean.setSecurityFeaturesName(model.getSecurityFeaturesName());
		bean.setSecurityFeaturesType(model.getSecurityFeaturesType());

		return bean;
	}

	public static List<SecurityFeaturesBean> prepareListBean(List<SecurityFeaturesModel> listModel) {

		List<SecurityFeaturesBean> beans = null;

		if (listModel != null && !listModel.isEmpty()) {
			beans = new ArrayList<>();

			for (SecurityFeaturesModel model : listModel) {
				beans.add(prepareBean(model));
			}
		}

		return beans;
	}

	public static List<SecurityFeaturesModel> prepareListModel(List<SecurityFeaturesBean> beans) {

		List<SecurityFeaturesModel> listModel = null;

		if (beans != null && !beans.isEmpty()) {
			listModel = new ArrayList<>();

			for (SecurityFeaturesBean bean : beans) {
				listModel.add(prepareModel(bean));
			}
		}

		return listModel;
	}
}
