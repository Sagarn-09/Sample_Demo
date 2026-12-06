package application.bean;


import java.sql.Timestamp;

public class Sheet25UpsDTO {

    private int id;
    private String filename;
    private String batchNo;
    private int noOfTotalRecord;
    private int noOfCorrectRecord;
    private String createdBy;
    private Timestamp createdAt;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public int getNoOfTotalRecord() {
        return noOfTotalRecord;
    }

    public void setNoOfTotalRecord(int noOfTotalRecord) {
        this.noOfTotalRecord = noOfTotalRecord;
    }

    public int getNoOfCorrectRecord() {
        return noOfCorrectRecord;
    }

    public void setNoOfCorrectRecord(int noOfCorrectRecord) {
        this.noOfCorrectRecord = noOfCorrectRecord;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}