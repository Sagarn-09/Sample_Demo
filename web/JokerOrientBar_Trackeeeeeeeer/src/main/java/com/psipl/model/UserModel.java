package com.psipl.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "XUserInfo")
public class UserModel implements Serializable {

	private static final long serialVersionUID = -723583058586873479L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "UserId")
	private Integer id = null;
	
	@Column(name = "Name")
	private String name = null;

	@Column(name = "UserName")
	private String userName = null;

	@Column(name = "UPassword")
	private String password = null;

//	@ManyToOne
//	@JoinColumn(name = "RoleId", nullable = true, updatable = true)
//	private RoleModel userRole;

	@Column(name = "RoleId")
	private String RoleId = null;

	
	@Column(name = "Department")
	private String Department = null;

	
	@Column(name = "IsDeleted")
	private String active = null;
	
	@Column(name = "ViewProcess")
	private String viewProcess = null;
	
	@Column(name = "UserType")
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
	
	
	
	

}