package com.psipl.model;

import java.io.Serializable;
import java.math.BigDecimal;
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
@Table(name = "PO_Master")
public class POMasterModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "AutoID")
	private Integer autoID;

	@Column(name = "PONo")
	private String poNo;

	@Column(name = "PODate")
	private Date poDate;

	@Column(name = "POQty", precision = 10, scale = 0)
	private BigDecimal poQty;

	@Column(name = "TenderNo")
	private String tenderNo;

	@Column(name = "POBalance", precision = 10, scale = 0)
	private BigDecimal poBalance;

	@ManyToOne
	@JoinColumn(name = "ClientID", nullable = true, updatable = true)
	private ClientMasterModel clientID;

	@Column(name = "POEndDate")
	private Date poEndDate;

	@ManyToOne
	@JoinColumn(name = "CategoryID", nullable = true, updatable = true)
	private JobCategoryMasterModel categoryID;

	@Column(name = "Document")
	private String document;

	@Column(name = "Document1")
	private String document1;

	@Column(name = "Document2")
	private String document2;

	@Column(name = "Document3")
	private String document3;

	@Column(name = "Document4")
	private String document4;

	@Column(name = "POEntryDate")
	private Date poEntryDate;

	@Column(name = "ActualPOEndDate")
	private Date actualPOEndDate;

	@Column(name = "IsExtendable")
	private Boolean isExtendable;

	@Column(name = "IsExtended")
	private Boolean isExtended;

	@Column(name = "TimeLineDays", precision = 10, scale = 0)
	private BigDecimal timeLineDays;

	@Column(name = "Note")
	private String note;

	@Column(name = "IsDeleted")
	private Boolean isDeleted;

	@Column(name = "IsTerminated")
	private Boolean isTerminated;

	@Column(name = "TerminateDate")
	private Date terminateDate;

	@Column(name = "TerminationReason")
	private String terminationReason;

	@Column(name = "POQuantityFor")
	private String poQuantityFor;

	public Integer getAutoID() {
		return autoID;
	}

	public void setAutoID(Integer autoID) {
		this.autoID = autoID;
	}

	public String getPoNo() {
		return poNo;
	}

	public void setPoNo(String poNo) {
		this.poNo = poNo;
	}

	public Date getPoDate() {
		return poDate;
	}

	public void setPoDate(Date poDate) {
		this.poDate = poDate;
	}

	public BigDecimal getPoQty() {
		return poQty;
	}

	public void setPoQty(BigDecimal poQty) {
		this.poQty = poQty;
	}

	public String getTenderNo() {
		return tenderNo;
	}

	public void setTenderNo(String tenderNo) {
		this.tenderNo = tenderNo;
	}

	public BigDecimal getPoBalance() {
		return poBalance;
	}

	public void setPoBalance(BigDecimal poBalance) {
		this.poBalance = poBalance;
	}

	public ClientMasterModel getClientID() {
		return clientID;
	}

	public void setClientID(ClientMasterModel clientID) {
		this.clientID = clientID;
	}

	public JobCategoryMasterModel getCategoryID() {
		return categoryID;
	}

	public void setCategoryID(JobCategoryMasterModel categoryID) {
		this.categoryID = categoryID;
	}

	public Date getPoEndDate() {
		return poEndDate;
	}

	public void setPoEndDate(Date poEndDate) {
		this.poEndDate = poEndDate;
	}

	public String getDocument() {
		return document;
	}

	public void setDocument(String document) {
		this.document = document;
	}

	public String getDocument1() {
		return document1;
	}

	public void setDocument1(String document1) {
		this.document1 = document1;
	}

	public String getDocument2() {
		return document2;
	}

	public void setDocument2(String document2) {
		this.document2 = document2;
	}

	public String getDocument3() {
		return document3;
	}

	public void setDocument3(String document3) {
		this.document3 = document3;
	}

	public String getDocument4() {
		return document4;
	}

	public void setDocument4(String document4) {
		this.document4 = document4;
	}

	public Date getPoEntryDate() {
		return poEntryDate;
	}

	public void setPoEntryDate(Date poEntryDate) {
		this.poEntryDate = poEntryDate;
	}

	public Date getActualPOEndDate() {
		return actualPOEndDate;
	}

	public void setActualPOEndDate(Date actualPOEndDate) {
		this.actualPOEndDate = actualPOEndDate;
	}

	public Boolean getIsExtendable() {
		return isExtendable;
	}

	public void setIsExtendable(Boolean isExtendable) {
		this.isExtendable = isExtendable;
	}

	public Boolean getIsExtended() {
		return isExtended;
	}

	public void setIsExtended(Boolean isExtended) {
		this.isExtended = isExtended;
	}

	public BigDecimal getTimeLineDays() {
		return timeLineDays;
	}

	public void setTimeLineDays(BigDecimal timeLineDays) {
		this.timeLineDays = timeLineDays;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public Boolean getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

	public Boolean getIsTerminated() {
		return isTerminated;
	}

	public void setIsTerminated(Boolean isTerminated) {
		this.isTerminated = isTerminated;
	}

	public Date getTerminateDate() {
		return terminateDate;
	}

	public void setTerminateDate(Date terminateDate) {
		this.terminateDate = terminateDate;
	}

	public String getTerminationReason() {
		return terminationReason;
	}

	public void setTerminationReason(String terminationReason) {
		this.terminationReason = terminationReason;
	}

	public String getPoQuantityFor() {
		return poQuantityFor;
	}

	public void setPoQuantityFor(String poQuantityFor) {
		this.poQuantityFor = poQuantityFor;
	}

}