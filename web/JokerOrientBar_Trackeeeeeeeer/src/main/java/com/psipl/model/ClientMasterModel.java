package com.psipl.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "ClientMaster")
public class ClientMasterModel implements Serializable {

	private static final long serialVersionUID = -723583058586873479L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ClientMasterAutoId")
	private Integer clientMasterAutoId = null;

	@Column(name = "ClientName")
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

}