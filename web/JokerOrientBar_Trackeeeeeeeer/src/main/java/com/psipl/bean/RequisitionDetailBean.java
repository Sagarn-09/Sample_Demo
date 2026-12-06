package com.psipl.bean;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.psipl.model.RequisitionDetailModel;

public class RequisitionDetailBean implements Serializable {
	private static final long serialVersionUID = -723583058586873479L;

	private BigDecimal autoID = null;
	private BigDecimal requisitionNo = null;
	private Date proofDate = null;
	private String jobSize = null;

	private String section1 = null;
	private String section1Paper = null;
	private String section1GSM = null;
	private String section1ColorFront = null;
	private String section1ColorBack = null;

	private String section2 = null;
	private String section2Paper = null;
	private String section2GSM = null;
	private String section2ColorFront = null;
	private String section2ColorBack = null;

	private String section3 = null;
	private String section3Paper = null;
	private String section3GSM = null;
	private String section3ColorFront = null;
	private String section3ColorBack = null;

	private String fabrication = null;

	private String cardCertPaper = null;
	private String cardCertGSM = null;
	private String cardCertMicron = null;
	private String cardCertColorFront = null;
	private String cardCertColorBack = null;
	private String cardCertColorSize = null;
	private String cardCertVDPSimplexDuplex = null;
	private String cardCertColor = null;
	private String cardCertFoil = null;
	private String cardCertEmboss = null;
	private String cardCertHologram = null;
	private String cardCertLamination = null;
	private String cardCertInlay = null;
	private String cardCertChip = null;
	private String cardCertChipType = null;
	private String cardCertSerialNumber = null;

	private String splRequest = null;
	private String deliveryInstructions = null;
	private String contactPerson = null;
	private String telephoneNo = null;
	private String securityFeatures = null;
	private String remark = null;

	private Boolean isUsed = null;
	private Boolean isDeleted = null;

	public BigDecimal getAutoID() {
		return autoID;
	}

	public void setAutoID(BigDecimal autoID) {
		this.autoID = autoID;
	}

	public BigDecimal getRequisitionNo() {
		return requisitionNo;
	}

	public void setRequisitionNo(BigDecimal requisitionNo) {
		this.requisitionNo = requisitionNo;
	}

	public Date getProofDate() {
		return proofDate;
	}

	public void setProofDate(Date proofDate) {
		this.proofDate = proofDate;
	}

	public String getJobSize() {
		return jobSize;
	}

	public void setJobSize(String jobSize) {
		this.jobSize = jobSize;
	}

	public String getSection1() {
		return section1;
	}

	public void setSection1(String section1) {
		this.section1 = section1;
	}

	public String getSection1Paper() {
		return section1Paper;
	}

	public void setSection1Paper(String section1Paper) {
		this.section1Paper = section1Paper;
	}

	public String getSection1GSM() {
		return section1GSM;
	}

	public void setSection1GSM(String section1gsm) {
		section1GSM = section1gsm;
	}

	public String getSection1ColorFront() {
		return section1ColorFront;
	}

	public void setSection1ColorFront(String section1ColorFront) {
		this.section1ColorFront = section1ColorFront;
	}

	public String getSection1ColorBack() {
		return section1ColorBack;
	}

	public void setSection1ColorBack(String section1ColorBack) {
		this.section1ColorBack = section1ColorBack;
	}

	public String getSection2() {
		return section2;
	}

	public void setSection2(String section2) {
		this.section2 = section2;
	}

	public String getSection2Paper() {
		return section2Paper;
	}

	public void setSection2Paper(String section2Paper) {
		this.section2Paper = section2Paper;
	}

	public String getSection2GSM() {
		return section2GSM;
	}

	public void setSection2GSM(String section2gsm) {
		section2GSM = section2gsm;
	}

	public String getSection2ColorFront() {
		return section2ColorFront;
	}

	public void setSection2ColorFront(String section2ColorFront) {
		this.section2ColorFront = section2ColorFront;
	}

	public String getSection2ColorBack() {
		return section2ColorBack;
	}

	public void setSection2ColorBack(String section2ColorBack) {
		this.section2ColorBack = section2ColorBack;
	}

	public String getSection3() {
		return section3;
	}

	public void setSection3(String section3) {
		this.section3 = section3;
	}

	public String getSection3Paper() {
		return section3Paper;
	}

	public void setSection3Paper(String section3Paper) {
		this.section3Paper = section3Paper;
	}

	public String getSection3GSM() {
		return section3GSM;
	}

	public void setSection3GSM(String section3gsm) {
		section3GSM = section3gsm;
	}

	public String getSection3ColorFront() {
		return section3ColorFront;
	}

	public void setSection3ColorFront(String section3ColorFront) {
		this.section3ColorFront = section3ColorFront;
	}

	public String getSection3ColorBack() {
		return section3ColorBack;
	}

	public void setSection3ColorBack(String section3ColorBack) {
		this.section3ColorBack = section3ColorBack;
	}

	public String getFabrication() {
		return fabrication;
	}

	public void setFabrication(String fabrication) {
		this.fabrication = fabrication;
	}

	public String getCardCertPaper() {
		return cardCertPaper;
	}

	public void setCardCertPaper(String cardCertPaper) {
		this.cardCertPaper = cardCertPaper;
	}

	public String getCardCertGSM() {
		return cardCertGSM;
	}

	public void setCardCertGSM(String cardCertGSM) {
		this.cardCertGSM = cardCertGSM;
	}

	public String getCardCertMicron() {
		return cardCertMicron;
	}

	public void setCardCertMicron(String cardCertMicron) {
		this.cardCertMicron = cardCertMicron;
	}

	public String getCardCertColorFront() {
		return cardCertColorFront;
	}

	public void setCardCertColorFront(String cardCertColorFront) {
		this.cardCertColorFront = cardCertColorFront;
	}

	public String getCardCertColorBack() {
		return cardCertColorBack;
	}

	public void setCardCertColorBack(String cardCertColorBack) {
		this.cardCertColorBack = cardCertColorBack;
	}

	public String getCardCertColorSize() {
		return cardCertColorSize;
	}

	public void setCardCertColorSize(String cardCertColorSize) {
		this.cardCertColorSize = cardCertColorSize;
	}

	public String getCardCertVDPSimplexDuplex() {
		return cardCertVDPSimplexDuplex;
	}

	public void setCardCertVDPSimplexDuplex(String cardCertVDPSimplexDuplex) {
		this.cardCertVDPSimplexDuplex = cardCertVDPSimplexDuplex;
	}

	public String getCardCertColor() {
		return cardCertColor;
	}

	public void setCardCertColor(String cardCertColor) {
		this.cardCertColor = cardCertColor;
	}

	public String getCardCertFoil() {
		return cardCertFoil;
	}

	public void setCardCertFoil(String cardCertFoil) {
		this.cardCertFoil = cardCertFoil;
	}

	public String getCardCertEmboss() {
		return cardCertEmboss;
	}

	public void setCardCertEmboss(String cardCertEmboss) {
		this.cardCertEmboss = cardCertEmboss;
	}

	public String getCardCertHologram() {
		return cardCertHologram;
	}

	public void setCardCertHologram(String cardCertHologram) {
		this.cardCertHologram = cardCertHologram;
	}

	public String getCardCertLamination() {
		return cardCertLamination;
	}

	public void setCardCertLamination(String cardCertLamination) {
		this.cardCertLamination = cardCertLamination;
	}

	public String getCardCertInlay() {
		return cardCertInlay;
	}

	public void setCardCertInlay(String cardCertInlay) {
		this.cardCertInlay = cardCertInlay;
	}

	public String getCardCertChip() {
		return cardCertChip;
	}

	public void setCardCertChip(String cardCertChip) {
		this.cardCertChip = cardCertChip;
	}

	public String getCardCertChipType() {
		return cardCertChipType;
	}

	public void setCardCertChipType(String cardCertChipType) {
		this.cardCertChipType = cardCertChipType;
	}

	public String getCardCertSerialNumber() {
		return cardCertSerialNumber;
	}

	public void setCardCertSerialNumber(String cardCertSerialNumber) {
		this.cardCertSerialNumber = cardCertSerialNumber;
	}

	public String getSplRequest() {
		return splRequest;
	}

	public void setSplRequest(String splRequest) {
		this.splRequest = splRequest;
	}

	public String getDeliveryInstructions() {
		return deliveryInstructions;
	}

	public void setDeliveryInstructions(String deliveryInstructions) {
		this.deliveryInstructions = deliveryInstructions;
	}

	public String getContactPerson() {
		return contactPerson;
	}

	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	public String getTelephoneNo() {
		return telephoneNo;
	}

	public void setTelephoneNo(String telephoneNo) {
		this.telephoneNo = telephoneNo;
	}

	public String getSecurityFeatures() {
		return securityFeatures;
	}

	public void setSecurityFeatures(String securityFeatures) {
		this.securityFeatures = securityFeatures;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public Boolean getIsUsed() {
		return isUsed;
	}

	public void setIsUsed(Boolean isUsed) {
		this.isUsed = isUsed;
	}

	public Boolean getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

	public static RequisitionDetailModel prepareModel(RequisitionDetailBean bean) {

		if (bean == null) {
			return null;
		}

		RequisitionDetailModel model = new RequisitionDetailModel();

		model.setAutoID(bean.getAutoID());
		model.setRequisitionNo(bean.getRequisitionNo());
		model.setProofDate(bean.getProofDate());
		model.setJobSize(bean.getJobSize());

		model.setSection1(bean.getSection1());
		model.setSection1Paper(bean.getSection1Paper());
		model.setSection1GSM(bean.getSection1GSM());
		model.setSection1ColorFront(bean.getSection1ColorFront());
		model.setSection1ColorBack(bean.getSection1ColorBack());

		model.setSection2(bean.getSection2());
		model.setSection2Paper(bean.getSection2Paper());
		model.setSection2GSM(bean.getSection2GSM());
		model.setSection2ColorFront(bean.getSection2ColorFront());
		model.setSection2ColorBack(bean.getSection2ColorBack());

		model.setSection3(bean.getSection3());
		model.setSection3Paper(bean.getSection3Paper());
		model.setSection3GSM(bean.getSection3GSM());
		model.setSection3ColorFront(bean.getSection3ColorFront());
		model.setSection3ColorBack(bean.getSection3ColorBack());

		model.setFabrication(bean.getFabrication());

		model.setCardCertPaper(bean.getCardCertPaper());
		model.setCardCertGSM(bean.getCardCertGSM());
		model.setCardCertMicron(bean.getCardCertMicron());
		model.setCardCertColorFront(bean.getCardCertColorFront());
		model.setCardCertColorBack(bean.getCardCertColorBack());
		model.setCardCertColorSize(bean.getCardCertColorSize());
		model.setCardCertVDPSimplexDuplex(bean.getCardCertVDPSimplexDuplex());
		model.setCardCertColor(bean.getCardCertColor());
		model.setCardCertFoil(bean.getCardCertFoil());
		model.setCardCertEmboss(bean.getCardCertEmboss());
		model.setCardCertHologram(bean.getCardCertHologram());
		model.setCardCertLamination(bean.getCardCertLamination());
		model.setCardCertInlay(bean.getCardCertInlay());
		model.setCardCertChip(bean.getCardCertChip());
		model.setCardCertChipType(bean.getCardCertChipType());
		model.setCardCertSerialNumber(bean.getCardCertSerialNumber());

		model.setSplRequest(bean.getSplRequest());
		model.setDeliveryInstructions(bean.getDeliveryInstructions());
		model.setContactPerson(bean.getContactPerson());
		model.setTelephoneNo(bean.getTelephoneNo());
		model.setSecurityFeatures(bean.getSecurityFeatures());
		model.setRemark(bean.getRemark());

		model.setIsUsed(bean.getIsUsed());
		model.setIsDeleted(bean.getIsDeleted());

		return model;
	}

	public static RequisitionDetailBean prepareBean(RequisitionDetailModel model) {

		if (model == null) {
			return null;
		}

		RequisitionDetailBean bean = new RequisitionDetailBean();

		bean.setAutoID(model.getAutoID());
		bean.setRequisitionNo(model.getRequisitionNo());
		bean.setProofDate(model.getProofDate());
		bean.setJobSize(model.getJobSize());

		bean.setSection1(model.getSection1());
		bean.setSection1Paper(model.getSection1Paper());
		bean.setSection1GSM(model.getSection1GSM());
		bean.setSection1ColorFront(model.getSection1ColorFront());
		bean.setSection1ColorBack(model.getSection1ColorBack());

		bean.setSection2(model.getSection2());
		bean.setSection2Paper(model.getSection2Paper());
		bean.setSection2GSM(model.getSection2GSM());
		bean.setSection2ColorFront(model.getSection2ColorFront());
		bean.setSection2ColorBack(model.getSection2ColorBack());

		bean.setSection3(model.getSection3());
		bean.setSection3Paper(model.getSection3Paper());
		bean.setSection3GSM(model.getSection3GSM());
		bean.setSection3ColorFront(model.getSection3ColorFront());
		bean.setSection3ColorBack(model.getSection3ColorBack());

		bean.setFabrication(model.getFabrication());

		bean.setCardCertPaper(model.getCardCertPaper());
		bean.setCardCertGSM(model.getCardCertGSM());
		bean.setCardCertMicron(model.getCardCertMicron());
		bean.setCardCertColorFront(model.getCardCertColorFront());
		bean.setCardCertColorBack(model.getCardCertColorBack());
		bean.setCardCertColorSize(model.getCardCertColorSize());
		bean.setCardCertVDPSimplexDuplex(model.getCardCertVDPSimplexDuplex());
		bean.setCardCertColor(model.getCardCertColor());
		bean.setCardCertFoil(model.getCardCertFoil());
		bean.setCardCertEmboss(model.getCardCertEmboss());
		bean.setCardCertHologram(model.getCardCertHologram());
		bean.setCardCertLamination(model.getCardCertLamination());
		bean.setCardCertInlay(model.getCardCertInlay());
		bean.setCardCertChip(model.getCardCertChip());
		bean.setCardCertChipType(model.getCardCertChipType());
		bean.setCardCertSerialNumber(model.getCardCertSerialNumber());

		bean.setSplRequest(model.getSplRequest());
		bean.setDeliveryInstructions(model.getDeliveryInstructions());
		bean.setContactPerson(model.getContactPerson());
		bean.setTelephoneNo(model.getTelephoneNo());
		bean.setSecurityFeatures(model.getSecurityFeatures());
		bean.setRemark(model.getRemark());

		bean.setIsUsed(model.getIsUsed());
		bean.setIsDeleted(model.getIsDeleted());

		return bean;
	}

	// List of Model to List of Bean

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static List<RequisitionDetailBean> prepareListBean(List<RequisitionDetailModel> listModel) {

		List<RequisitionDetailBean> beans = null;

		if (listModel != null && !listModel.isEmpty()) {

			beans = new ArrayList();

			for (RequisitionDetailModel model : listModel) {
				beans.add(prepareBean(model));
			}
		}

		return beans;
	}

	// List of Bean to List of Model

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static List<RequisitionDetailModel> prepareListModel(List<RequisitionDetailBean> beans) {

		List<RequisitionDetailModel> listModel = null;

		if (beans != null && !beans.isEmpty()) {

			listModel = new ArrayList();

			for (RequisitionDetailBean bean : beans) {
				listModel.add(prepareModel(bean));
			}
		}

		return listModel;
	}

}
