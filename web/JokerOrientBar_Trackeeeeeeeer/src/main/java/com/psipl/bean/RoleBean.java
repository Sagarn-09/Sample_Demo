package com.psipl.bean;

import com.psipl.model.RoleModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class RoleBean implements Serializable {

	@Override
	public String toString() {
		return "RoleBean [id=" + id + ", roleSequece=" + roleSequece + ", roleName=" + roleName + ", createdBy="
				+ createdBy + ", createdOn=" + createdOn + ", active=" + active + "]";
	}

	private static final long serialVersionUID = -723583058586873479L;
	private Integer id = null;
	private Integer roleSequece = 0;
	private String roleName = null;
	private Integer createdBy = null;
	private Date createdOn = null;
	private Boolean active = false;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getRoleSequece() {
		return this.roleSequece;
	}

	public void setRoleSequece(Integer roleSequece) {
		this.roleSequece = roleSequece;
	}

	public String getRoleName() {
		return this.roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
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

	public Boolean getActive() {
		return this.active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public static RoleModel prepareModel(RoleBean bean) {
		if (bean == null) {
			return null;
		}
		RoleModel model = new RoleModel();
		model.setId(bean.getId());
		model.setRoleName(bean.getRoleName());
		model.setRoleSequece(bean.getRoleSequece());
		model.setCreatedBy(bean.getCreatedBy());
		model.setCreatedOn(bean.getCreatedOn());
		model.setActive(bean.getActive());
		return model;
	}

	public static RoleBean prepareBean(RoleModel model) {
		if (model == null) {
			return null;
		}
		RoleBean bean = new RoleBean();
		bean.setId(model.getId());
		bean.setRoleName(model.getRoleName());
		bean.setRoleSequece(model.getRoleSequece());
		bean.setCreatedBy(model.getCreatedBy());
		bean.setCreatedOn(model.getCreatedOn());
		bean.setActive(model.getActive());
		return bean;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static List<RoleBean> prepareListBean(List<RoleModel> listModel) {
		List<RoleBean> beans = null;
		if (listModel != null && !listModel.isEmpty()) {
			beans = new ArrayList();
			for (RoleModel model : listModel) {
				beans.add(prepareBean(model));
			}
		}
		return beans;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static List<RoleModel> prepareListModel(List<RoleBean> beans) {
		List<RoleModel> listModel = null;
		if (beans != null && !beans.isEmpty()) {
			listModel = new ArrayList();
			for (RoleBean bean : beans) {
				listModel.add(prepareModel(bean));
			}
		}
		return listModel;
	}
}
