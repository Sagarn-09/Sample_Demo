package com.psipl.model;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "rolemenu")
public class RoleMenuModel implements Serializable {

	private static final long serialVersionUID = -723583058586873479L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id = null;

	@Column(name = "menuName")
	private String menuName = null;

	@ManyToOne
	@JoinColumn(name = "menuParentID")
	private RoleMenuModel menuParent;

	@Column(name = "roleId")
	private Integer roleId = 0;

	@Column(name = "active")
	private Boolean active = false;

	@Column(name = "insertRecord")
	private Boolean insertRecord = false;

	@Column(name = "updateRecord")
	private Boolean updateRecord = false;

	@Column(name = "disableRecord")
	private Boolean disableRecord = false;

	@Column(name = "displayRecord")
	private Boolean displayRecord = false;

	@Column(name = "created_by")
	private Integer createdBy = 0;

	@Column(name = "created_on", updatable = false)
	private Date createdOn = null;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getMenuName() {
		return menuName;
	}

	public void setMenuName(String menuName) {
		this.menuName = menuName;
	}

	public RoleMenuModel getMenuParent() {
		return menuParent;
	}

	public void setMenuParent(RoleMenuModel menuParent) {
		this.menuParent = menuParent;
	}

	public Integer getRoleId() {
		return roleId;
	}

	public void setRoleId(Integer roleId) {
		this.roleId = roleId;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public Boolean getInsertRecord() {
		return insertRecord;
	}

	public void setInsertRecord(Boolean insertRecord) {
		this.insertRecord = insertRecord;
	}

	public Boolean getUpdateRecord() {
		return updateRecord;
	}

	public void setUpdateRecord(Boolean updateRecord) {
		this.updateRecord = updateRecord;
	}

	public Boolean getDisableRecord() {
		return disableRecord;
	}

	public void setDisableRecord(Boolean disableRecord) {
		this.disableRecord = disableRecord;
	}

	public Boolean getDisplayRecord() {
		return displayRecord;
	}

	public void setDisplayRecord(Boolean displayRecord) {
		this.displayRecord = displayRecord;
	}

	public Integer getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(Date createdOn) {
		this.createdOn = createdOn;
	}

}
