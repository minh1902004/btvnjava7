package day7.btvn;

public class PhuongTien {
    protected String soXe;
    protected String nhaSanXuat;
    protected int namSX;
    protected String mauXe;
    protected ChuXe chuXe;

    public PhuongTien(String soXe, String nhaSanXuat, int namSX, String mauXe, ChuXe chuXe) {
        this.soXe = soXe;
        this.nhaSanXuat = nhaSanXuat;
        this.namSX = namSX;
        this.mauXe = mauXe;
        this.chuXe = chuXe;
    }

    public String getSoXe() {
        return soXe;
    }

    public String getNhaSanXuat() {
        return nhaSanXuat;
    }

    public ChuXe getChuXe() {
        return chuXe;
    }

    @Override
    public String toString() {
        return  "So xe: " + soXe + ", Hang: " + nhaSanXuat + ", Nam: " + namSX + ", Mau: " + mauXe + ", " + chuXe;
    }
}
