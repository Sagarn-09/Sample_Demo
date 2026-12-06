package com.psipl.bean;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.psipl.model.POMasterModel;

public class POMasterBean implements Serializable {
	private static final long serialVersionUID = -723583058586873479L;
	
	

	@Override
	public String toString() {
		return "POMasterBean [autoID=" + autoID + ", poNo=" + poNo + ", poDate=" + poDate + ", poQty=" + poQty
				+ ", tenderNo=" + tenderNo + ", poBalance=" + poBalance + ", clientID=" + clientID + ", poEndDate="
				+ poEndDate + ", categoryID=" + categoryID + ", document=" + document + ", document1=" + document1
				+ ", document2=" + document2 + ", document3=" + document3 + ", document4=" + document4
				+ ", poEntryDate=" + poEntryDate + ", actualPOEndDate=" + actualPOEndDate + ", isExtendable="
				+ isExtendable + ", isExtended=" + isExtended + ", timeLineDays=" + timeLineDays + ", note=" + note
				+ ", isDeleted=" + isDeleted + ", isTerminated=" + isTerminated + ", terminateDate=" + terminateDate
				+ ", terminationReason=" + terminationReason + ", poQuantityFor=" + poQuantityFor + ", clientName="
				+ clientName + ", categoryName=" + categoryName + ", fromDate=" + fromDate + ", toDate=" + toDate
				+ ", filterType=" + filterType + ", data=" + data + ", pageNumber=" + pageNumber + "]";
	}

	private Integer autoID = null;
	private String poNo = null;
	private Date poDate = null;
	private BigDecimal poQty = null;
	private String tenderNo = null;
	private BigDecimal poBalance = null;
	private ClientMasterBean clientID = null;
	private Date poEndDate = null;
	private JobCategoryMasterBean categoryID = null;

	private String document = null;
	private String document1 = null;
	private String document2 = null;
	private String document3 = null;
	private String document4 = null;

	private Date poEntryDate = null;
	private Date actualPOEndDate = null;

	private Boolean isExtendable = null;
	private Boolean isExtended = null;

	private BigDecimal timeLineDays = null;

	private String note = null;

	private Boolean isDeleted = null;
	private Boolean isTerminated = null;

	private Date terminateDate = null;
	private String terminationReason = null;

	private String poQuantityFor = null;

	// Additional fields for search/filter purposes
	private String clientName = null;
	private String categoryName = null;
	private Date fromDate = null;
	private Date toDate = null;
	private String filterType = null;
	private String data = null;
	private Integer pageNumber = 1;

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

	public ClientMasterBean getClientID() {
		return clientID;
	}

	public void setClientID(ClientMasterBean clientID) {
		this.clientID = clientID;
	}

	public JobCategoryMasterBean getCategoryID() {
		return categoryID;
	}

	public void setCategoryID(JobCategoryMasterBean categoryID) {
		this.categoryID = categoryID;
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

	public String getClientName() {
		return clientName;
	}

	public void setClientName(String clientName) {
		this.clientName = clientName;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public Date getFromDate() {
		return fromDate;
	}

	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}

	public Date getToDate() {
		return toDate;
	}

	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}

	public String getFilterType() {
		return filterType;
	}

	public void setFilterType(String filterType) {
		this.filterType = filterType;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public Integer getPageNumber() {
		return pageNumber;
	}

	public void setPageNumber(Integer pageNumber) {
		this.pageNumber = pageNumber;
	}

	public static POMasterModel prepareModel(POMasterBean bean) {

		if (bean == null) {
			return null;
		}

		POMasterModel model = new POMasterModel();

		model.setAutoID(bean.getAutoID());
		model.setPoNo(bean.getPoNo());
		model.setPoDate(bean.getPoDate());
		model.setPoQty(bean.getPoQty());
		model.setTenderNo(bean.getTenderNo());
		model.setPoBalance(bean.getPoBalance());
		// model.setClientID(bean.getClientID());
		model.setPoEndDate(bean.getPoEndDate());
		// model.setCategoryID(bean.getCategoryID());

		if (bean.getClientID() != null)
			model.setClientID(ClientMasterBean.prepareModel(bean.getClientID()));

		if (bean.getCategoryID() != null)
			model.setCategoryID(JobCategoryMasterBean.prepareModel(bean.getCategoryID()));

		model.setDocument(bean.getDocument());
		model.setDocument1(bean.getDocument1());
		model.setDocument2(bean.getDocument2());
		model.setDocument3(bean.getDocument3());
		model.setDocument4(bean.getDocument4());

		model.setPoEntryDate(bean.getPoEntryDate());
		model.setActualPOEndDate(bean.getActualPOEndDate());

		model.setIsExtendable(bean.getIsExtendable());
		model.setIsExtended(bean.getIsExtended());

		model.setTimeLineDays(bean.getTimeLineDays());

		model.setNote(bean.getNote());

		model.setIsDeleted(bean.getIsDeleted());
		model.setIsTerminated(bean.getIsTerminated());

		model.setTerminateDate(bean.getTerminateDate());
		model.setTerminationReason(bean.getTerminationReason());

		model.setPoQuantityFor(bean.getPoQuantityFor());

		return model;
	}

	// Model to Bean
	public static POMasterBean prepareBean(POMasterModel model) {

		if (model == null) {
			return null;
		}

		POMasterBean bean = new POMasterBean();

		bean.setAutoID(model.getAutoID());
		bean.setPoNo(model.getPoNo());
		bean.setPoDate(model.getPoDate());
		bean.setPoQty(model.getPoQty());
		bean.setTenderNo(model.getTenderNo());
		bean.setPoBalance(model.getPoBalance());
		// bean.setClientID(model.getClientID());
		bean.setPoEndDate(model.getPoEndDate());
		// bean.setCategoryID(model.getCategoryID());

		if (model.getClientID() != null)
			bean.setClientID(ClientMasterBean.prepareBean(model.getClientID()));

		if (model.getCategoryID() != null)
			bean.setCategoryID(JobCategoryMasterBean.prepareBean(model.getCategoryID()));

		bean.setDocument(model.getDocument());
		bean.setDocument1(model.getDocument1());
		bean.setDocument2(model.getDocument2());
		bean.setDocument3(model.getDocument3());
		bean.setDocument4(model.getDocument4());

		bean.setPoEntryDate(model.getPoEntryDate());
		bean.setActualPOEndDate(model.getActualPOEndDate());

		bean.setIsExtendable(model.getIsExtendable());
		bean.setIsExtended(model.getIsExtended());

		bean.setTimeLineDays(model.getTimeLineDays());

		bean.setNote(model.getNote());

		bean.setIsDeleted(model.getIsDeleted());
		bean.setIsTerminated(model.getIsTerminated());

		bean.setTerminateDate(model.getTerminateDate());
		bean.setTerminationReason(model.getTerminationReason());

		bean.setPoQuantityFor(model.getPoQuantityFor());

		return bean;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static List<POMasterBean> prepareListBean(List<POMasterModel> listModel) {

		List<POMasterBean> beans = null;

		if (listModel != null && !listModel.isEmpty()) {

			beans = new ArrayList();

			for (POMasterModel model : listModel) {
				beans.add(prepareBean(model));
			}
		}

		return beans;
	}

	// List of Bean to List of Model
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static List<POMasterModel> prepareListModel(List<POMasterBean> beans) {

		List<POMasterModel> listModel = null;

		if (beans != null && !beans.isEmpty()) {

			listModel = new ArrayList();

			for (POMasterBean bean : beans) {
				listModel.add(prepareModel(bean));
			}
		}

		return listModel;
	}
}
