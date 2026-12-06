package application.bean;


import java.io.Serializable;
import java.util.Objects;

public class ResponseFileItem implements Serializable {
   
    private static final long serialVersionUID = 1L;

    private int id;
    private String batchNo;

    public ResponseFileItem() {
    }

    public ResponseFileItem(int id, String batchNo) {
        this.id = id;
        this.batchNo = batchNo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    @Override
    public String toString() {
        return batchNo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ResponseFileItem)) {
            return false;
        }
        ResponseFileItem that = (ResponseFileItem) o;
        return id == that.id && Objects.equals(batchNo, that.batchNo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, batchNo);
    }
}