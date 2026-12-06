package com.psipl.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.psipl.model.RoleMenuModel;

public class RoleMenuBean implements Serializable {

	@Override
	public String toString() {
		return "RoleMenuBean [id=" + id + ", insertList=" + insertList + ", modeRequest=" + modeRequest + ", menuName="
				+ menuName + ", menuParent=" + menuParent + ", roleId=" + roleId + ", insertRecord=" + insertRecord
				+ ", updateRecord=" + updateRecord + ", disableRecord=" + disableRecord + ", displayRecord="
				+ displayRecord + ", createdBy=" + createdBy + ", createdOn=" + createdOn + ", active=" + active + "]";
	}

	private static final long serialVersionUID = -723583058586873479L;
	private Integer id = null;
	@SuppressWarnings({ "rawtypes", "unchecked" })
	private List<RoleMenuBean> insertList = new ArrayList();
	private String modeRequest = "save";
	private String menuName = null;
	private RoleMenuBean menuParent = null;
	private Integer roleId = 0;
	private Boolean insertRecord = false;
	private Boolean updateRecord = false;
	private Boolean disableRecord = false;
	private Boolean displayRecord = false;
	private Integer createdBy = 0;
	private Date createdOn = null;
	private Boolean active = false;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getModeRequest() {
		return this.modeRequest;
	}

	public void setModeRequest(String modeRequest) {
		this.modeRequest = modeRequest;
	}

	public List<RoleMenuBean> getInsertList() {
		return this.insertList;
	}

	public void setInsertList(List<RoleMenuBean> insertList) {
		this.insertList = insertList;
	}

	public String getMenuName() {
		return this.menuName;
	}

	public void setMenuName(String menuName) {
		this.menuName = menuName;
	}

	public RoleMenuBean getMenuParent() {
		return this.menuParent;
	}

	public void setMenuParent(RoleMenuBean menuParent) {
		this.menuParent = menuParent;
	}

	public Integer getRoleId() {
		return this.roleId;
	}

	public void setRoleId(Integer roleId) {
		this.roleId = roleId;
	}

	public Boolean getActive() {
		return this.active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public Boolean getInsertRecord() {
		return this.insertRecord;
	}

	public void setInsertRecord(Boolean insertRecord) {
		this.insertRecord = insertRecord;
	}

	public Boolean getUpdateRecord() {
		return this.updateRecord;
	}

	public void setUpdateRecord(Boolean updateRecord) {
		this.updateRecord = updateRecord;
	}

	public Boolean getDisableRecord() {
		return this.disableRecord;
	}

	public void setDisableRecord(Boolean disableRecord) {
		this.disableRecord = disableRecord;
	}

	public Boolean getDisplayRecord() {
		return this.displayRecord;
	}

	public void setDisplayRecord(Boolean displayRecord) {
		this.displayRecord = displayRecord;
	}

	public Integer getCreatedBy() {
		return this.createdBy;
	}

	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreatedOn() {
		return this.createdOn;
	}

	public void setCreatedOn(Date createdOn) {
		this.createdOn = createdOn;
	}

	public static RoleMenuModel prepareModel(RoleMenuBean bean) {
		if (bean == null) {
			return null;
		}

		RoleMenuModel model = new RoleMenuModel();
		model.setId(bean.getId());
		model.setMenuName(bean.getMenuName());

		if (bean.getMenuParent() != null && bean.getMenuParent().getId() > 0)
			model.setMenuParent(prepareModel(bean.getMenuParent()));

		model.setRoleId(bean.getRoleId());
		model.setActive(bean.getActive());
		model.setInsertRecord(bean.getInsertRecord());
		model.setUpdateRecord(bean.getUpdateRecord());
		model.setDisableRecord(bean.getDisableRecord());
		model.setDisplayRecord(bean.getDisplayRecord());
		model.setCreatedBy(bean.getCreatedBy());
		model.setCreatedOn(bean.getCreatedOn());
		return model;
	}

	public static RoleMenuBean prepareBean(RoleMenuModel model) {
		if (model == null) {
			return null;
		}

		RoleMenuBean bean = new RoleMenuBean();
		bean.setId(model.getId());
		bean.setMenuName(model.getMenuName());

		if (model.getMenuParent() != null && model.getMenuParent().getId() > 0)
			bean.setMenuParent(prepareBean(model.getMenuParent()));

		bean.setRoleId(model.getRoleId());
		bean.setActive(model.getActive());
		bean.setInsertRecord(model.getInsertRecord());
		bean.setUpdateRecord(model.getUpdateRecord());
		bean.setDisableRecord(model.getDisableRecord());
		bean.setDisplayRecord(model.getDisplayRecord());
		bean.setCreatedBy(model.getCreatedBy());
		bean.setCreatedOn(model.getCreatedOn());
		return bean;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static List<RoleMenuBean> prepareListBean(List<RoleMenuModel> listModel) {
		List<RoleMenuBean> beans = null;
		if (listModel != null && !listModel.isEmpty()) {
			beans = new ArrayList();
			for (RoleMenuModel model : listModel) {
				beans.add(prepareBean(model));
			}
		}
		return beans;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static List<RoleMenuModel> prepareListModel(List<RoleMenuBean> beans) {
		List<RoleMenuModel> listModel = null;
		if (beans != null && !beans.isEmpty()) {
			listModel = new ArrayList();
			for (RoleMenuBean bean : beans) {
				listModel.add(prepareModel(bean));
			}
		}
		return listModel;
	}
}
