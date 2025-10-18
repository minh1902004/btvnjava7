package day7.btvn;

public class XeMay extends PhuongTien {
    private double congSuat;

    public XeMay(String soXe, String nhaSanXuat, int namSX, String mauXe, ChuXe chuXe, double congSuat) {
        super(soXe, nhaSanXuat, namSX, mauXe, chuXe);
        this.congSuat = congSuat;
    }

    @Override
    public String toString() {
        return super.toString() + ", Cong suat: " + congSuat;
    }
}
