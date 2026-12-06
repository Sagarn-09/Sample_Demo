package application.bean;

public class CardDataDTO {

    public CardDataDTO(String photo, String itsId, String englishName, String arabicName) {
        this.photo = photo;
        this.itsId = itsId;
        this.englishName = englishName;
        this.arabicName = arabicName;
    }

    public CardDataDTO() {
    }

    private String photo;
    private String itsId;
    private String englishName;
    private String arabicName;

    public String getPhoto() {
        return photo;
    }

    public String getItsId() {
        return itsId;
    }

    public String getEnglishName() {
        return englishName;
    }

    public String getArabicName() {
        return arabicName;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public void setItsId(String itsId) {
        this.itsId = itsId;
    }

    public void setEnglishName(String englishName) {
        this.englishName = englishName;
    }

    public void setArabicName(String arabicName) {
        this.arabicName = arabicName;
    }

}
