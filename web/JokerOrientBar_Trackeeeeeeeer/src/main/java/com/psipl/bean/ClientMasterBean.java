package com.psipl.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.psipl.model.ClientMasterModel;

public class ClientMasterBean implements Serializable {
	private static final long serialVersionUID = -723583058586873479L;
	
	

	@Override
	public String toString() {
		return "ClientMasterBean [clientMasterAutoId=" + clientMasterAutoId + ", clientName=" + clientName + "]";
	}

	private Integer clientMasterAutoId = null;

	private String clientName = null;

	public Integer getClientMasterAutoId() {
		return clientMasterAutoId;
	}

	public void setClientMasterAutoId(Integer clientMasterAutoId) {
		this.clientMasterAutoId = clientMasterAutoId;
	}

	public String getClientName() {
		return clientName;
	}

	public void setClientName(String clientName) {
		this.clientName = clientName;
	}

	public static ClientMasterBean prepareBean(ClientMasterModel model) {
		if (model == null) {
			return null;
		}

		ClientMasterBean bean = new ClientMasterBean();

		bean.setClientMasterAutoId(model.getClientMasterAutoId());
		bean.setClientName(model.getClientName());

		return bean;
	}

	public static ClientMasterModel prepareModel(ClientMasterBean bean) {
		if (bean == null) {
			return null;
		}

		ClientMasterModel model = new ClientMasterModel();

		model.setClientMasterAutoId(bean.getClientMasterAutoId());
		model.setClientName(bean.getClientName());

		return model;
	}

	public static List<ClientMasterBean> prepareListBean(List<ClientMasterModel> listModel) {

		List<ClientMasterBean> beans = null;

		if (listModel != null && !listModel.isEmpty()) {
			beans = new ArrayList<>();

			for (ClientMasterModel model : listModel) {
				beans.add(prepareBean(model));
			}
		}

		return beans;
	}

	public static List<ClientMasterModel> prepareListModel(List<ClientMasterBean> beans) {

		List<ClientMasterModel> listModel = null;

		if (beans != null && !beans.isEmpty()) {
			listModel = new ArrayList<>();

			for (ClientMasterBean bean : beans) {
				listModel.add(prepareModel(bean));
			}
		}

		return listModel;
	}

}
