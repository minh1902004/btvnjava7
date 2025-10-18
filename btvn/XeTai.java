package day7.btvn;

public class XeTai extends PhuongTien {
    private double trongTai;

    public XeTai(String soXe, String nhaSanXuat, int namSX, String mauXe, ChuXe chuXe, double trongTai) {
        super(soXe, nhaSanXuat, namSX, mauXe, chuXe);
        this.trongTai = trongTai;
    }

    @Override
    public String toString() {
        return super.toString() + ", Trọng tải: " + trongTai + " tấn";
    }
}
