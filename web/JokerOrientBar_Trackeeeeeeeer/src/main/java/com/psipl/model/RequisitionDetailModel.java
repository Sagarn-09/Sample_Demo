package com.psipl.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "RequisitionDetail")
public class RequisitionDetailModel implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "AutoId", precision = 18, scale = 0)
    private BigDecimal autoID;

    @Column(name = "RequisitionNo", precision = 18, scale = 0)
    private BigDecimal requisitionNo;

    @Temporal(TemporalType.DATE)
    @Column(name = "ProofDate")
    private Date proofDate;

    @Column(name = "JobSize", length = 50)
    private String jobSize;

    @Column(name = "Section1", length = 100)
    private String section1;

    @Column(name = "Section1Paper", length = 50)
    private String section1Paper;

    @Column(name = "Section1GSM", length = 10)
    private String section1GSM;

    @Column(name = "Section1ColorFront", length = 10)
    private String section1ColorFront;

    @Column(name = "Section1ColorBack", length = 10)
    private String section1ColorBack;

    @Column(name = "Section2", length = 100)
    private String section2;

    @Column(name = "Section2Paper", length = 50)
    private String section2Paper;

    @Column(name = "Section2GSM", length = 10)
    private String section2GSM;

    @Column(name = "Section2ColorFront", length = 10)
    private String section2ColorFront;

    @Column(name = "Section2ColorBack", length = 10)
    private String section2ColorBack;

    @Column(name = "Section3", length = 100)
    private String section3;

    @Column(name = "Section3Paper", length = 50)
    private String section3Paper;

    @Column(name = "Section3GSM", length = 10)
    private String section3GSM;

    @Column(name = "Section3ColorFront", length = 10)
    private String section3ColorFront;

    @Column(name = "Section3ColorBack", length = 10)
    private String section3ColorBack;

    @Column(name = "Fabrication", length = 100)
    private String fabrication;

    @Column(name = "CardCertPaper", length = 50)
    private String cardCertPaper;

    @Column(name = "CardCertGSM", length = 50)
    private String cardCertGSM;

    @Column(name = "CardCertMicron", length = 50)
    private String cardCertMicron;

    @Column(name = "CardCertColorFront", length = 10)
    private String cardCertColorFront;

    @Column(name = "CardCertColorBack", length = 10)
    private String cardCertColorBack;

    @Column(name = "CardCertColorSize", length = 50)
    private String cardCertColorSize;

    @Column(name = "CardCertVDPSimplexDuplex", length = 50)
    private String cardCertVDPSimplexDuplex;

    @Column(name = "CardCertColor", length = 50)
    private String cardCertColor;

    @Column(name = "CardCertFoil", length = 50)
    private String cardCertFoil;

    @Column(name = "CardCertEmboss", length = 50)
    private String cardCertEmboss;

    @Column(name = "CardCertHologram", length = 50)
    private String cardCertHologram;

    @Column(name = "CardCertLamination", length = 50)
    private String cardCertLamination;

    @Column(name = "CardCertInlay", length = 50)
    private String cardCertInlay;

    @Column(name = "CardCertChip", length = 50)
    private String cardCertChip;

    @Column(name = "CardCertChipType", length = 50)
    private String cardCertChipType;

    @Column(name = "CardCertSerialNumber", length = 100)
    private String cardCertSerialNumber;

    @Column(name = "SplRequest", length = 200)
    private String splRequest;

    @Column(name = "DeliveryInstructions", length = 100)
    private String deliveryInstructions;

    @Column(name = "ContactPerson", length = 50)
    private String contactPerson;

    @Column(name = "TelephoneNo", length = 50)
    private String telephoneNo;

    @Column(name = "SecurityFeatures", length = 500)
    private String securityFeatures;

    @Column(name = "Remark", length = 300)
    private String remark;

    @Column(name = "IsUsed")
    private Boolean isUsed;

    @Column(name = "IsDeleted")
    private Boolean isDeleted;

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
    
    
    
}