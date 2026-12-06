package com.psipl.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.psipl.model.UserModel;

public class UserBean implements Serializable {
	private static final long serialVersionUID = -723583058586873479L;
	private Integer id = null;
	private String name = null;
	private String userName = null;
	private String password = null;
	private RoleBean userRole = null;
	private String active = null;
	
	private String RoleId = null;
	private String Department = null;
	private String viewProcess = null;
	
	private String UserType = null;
	
	

	public String getUserType() {
		return UserType;
	}

	public void setUserType(String userType) {
		UserType = userType;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public RoleBean getUserRole() {
		return userRole;
	}

	public void setUserRole(RoleBean userRole) {
		this.userRole = userRole;
	}

	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	public String getRoleId() {
		return RoleId;
	}

	public void setRoleId(String roleId) {
		RoleId = roleId;
	}

	public String getDepartment() {
		return Department;
	}

	public void setDepartment(String department) {
		Department = department;
	}
	
	public String getViewProcess() {
		return viewProcess;
	}

	public void setViewProcess(String viewProcess) {
		this.viewProcess = viewProcess;
	}
	

	public static UserModel prepareModel(UserBean bean) {
		if (bean == null) {
			return null;
		}
		UserModel model = new UserModel();
		model.setId(bean.getId());
		model.setName(bean.getName());
		model.setUserName(bean.getUserName());
		model.setPassword(bean.getPassword());
		model.setRoleId(bean.getRoleId());
		model.setDepartment(bean.getDepartment());
		model.setViewProcess(bean.getViewProcess());
		model.setUserType(bean.getUserType());

//		if (bean.getUserRole() != null)
//			model.setUserRole(RoleBean.prepareModel(bean.getUserRole()));

		model.setActive(bean.getActive());
		return model;
	}

	public static UserBean prepareBean(UserModel model) {
		if (model == null) {
			return null;
		}
		UserBean bean = new UserBean();
		bean.setId(model.getId());
		bean.setName(model.getName());
		bean.setUserName(model.getUserName());
		bean.setPassword(model.getPassword());
		bean.setRoleId(model.getRoleId());
		bean.setDepartment(model.getDepartment());
		bean.setViewProcess(model.getViewProcess());
		bean.setUserType(model.getUserType());

//		if (model.getUserRole() != null)
//			bean.setUserRole(RoleBean.prepareBean(model.getUserRole()));

		bean.setActive(model.getActive());
		return bean;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static List<UserBean> prepareListBean(List<UserModel> listModel) {
		List<UserBean> beans = null;
		if (listModel != null && !listModel.isEmpty()) {
			beans = new ArrayList();
			for (UserModel model : listModel) {
				beans.add(prepareBean(model));
			}
		}
		return beans;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static List<UserModel> prepareListModel(List<UserBean> beans) {
		List<UserModel> listModel = null;
		if (beans != null && !beans.isEmpty()) {
			listModel = new ArrayList();
			for (UserBean bean : beans) {
				listModel.add(prepareModel(bean));
			}
		}
		return listModel;
	}
}
