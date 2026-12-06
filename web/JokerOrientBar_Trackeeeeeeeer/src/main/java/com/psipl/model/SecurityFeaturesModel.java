package com.psipl.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SecurityFeatures")
public class SecurityFeaturesModel implements Serializable {

	private static final long serialVersionUID = -723583058586873479L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "SecurityFeaturesAutoID")
	private Long securityFeaturesAutoId = null;

	@Column(name = "SecurityFeaturesName")
	private String securityFeaturesName = null;

	@Column(name = "SecurityFeaturesType")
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
	
	

}