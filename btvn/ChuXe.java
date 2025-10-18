package day7.btvn;

public class ChuXe {
    private String soCmnd;
    private String hoTen;
    private String email;

    public ChuXe(String soCmnd, String hoTen, String email) {
        this.soCmnd = soCmnd;
        this.hoTen = hoTen;
        this.email = email;
    }

    public String getSoCmnd() {
        return soCmnd;
    }

    public String getHoTen() {
        return hoTen;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Chu xe: " + hoTen + " - CMND: " + soCmnd + " - Email: " + email;
    }
}
