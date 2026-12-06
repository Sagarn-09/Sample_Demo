package com.psipl.model;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "role")
public class RoleModel implements Serializable {

	@Override
	public String toString() {
		return "RoleModel [id=" + id + ", roleName=" + roleName + ", roleSequece=" + roleSequece + ", createdBy="
				+ createdBy + ", createdOn=" + createdOn + ", active=" + active + "]";
	}

	private static final long serialVersionUID = -723583058586873479L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id = null;

	@Column(name = "roleName")
	private String roleName = null;

	@Column(name = "roleSequece")
	private Integer roleSequece = 0;

	@Column(name = "created_by", updatable = false)
	private Integer createdBy = null;

	@Column(name = "created_on", updatable = false)
	private Date createdOn = null;

	@Column(name = "active")
	private Boolean active = false;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}

	public Integer getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}

	public Integer getRoleSequece() {
		return roleSequece;
	}

	public void setRoleSequece(Integer roleSequece) {
		this.roleSequece = roleSequece;
	}

	public Date getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(Date createdOn) {
		this.createdOn = createdOn;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

}
