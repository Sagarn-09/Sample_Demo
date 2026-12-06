package application.bean;

import java.sql.Timestamp;

public class FileHeaderDTO {

    @Override
    public String toString() {
        return "FileHeaderDTO{" + "id=" + id + ", filename=" + filename + ", batchNo=" + batchNo + ", noOfRecord=" + noOfRecord + ", createdBy=" + createdBy + ", createdAt=" + createdAt + '}';
    }

    private int id;
    private String filename;
    private String batchNo;
    private int noOfRecord;
    private String createdBy;
    private Timestamp createdAt;

    public FileHeaderDTO() {
    }

    public FileHeaderDTO(int id, String filename, String batchNo, int noOfRecord, String createdBy, Timestamp createdAt) {
        this.id = id;
        this.filename = filename;
        this.batchNo = batchNo;
        this.noOfRecord = noOfRecord;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
    }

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

    public int getNoOfRecord() {
        return noOfRecord;
    }

    public void setNoOfRecord(int noOfRecord) {
        this.noOfRecord = noOfRecord;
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
