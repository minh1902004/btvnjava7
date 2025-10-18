package day7.btvn;

public class OTo extends PhuongTien {
    private int soChoNgoi;
    private String kieuDongCo;

    public OTo(String soXe, String nhaSanXuat, int namSX, String mauXe, ChuXe chuXe, int soChoNgoi, String kieuDongCo) {
        super(soXe, nhaSanXuat, namSX, mauXe, chuXe);
        this.soChoNgoi = soChoNgoi;
        this.kieuDongCo = kieuDongCo;
    }

    @Override
    public String toString() {
        return super.toString() + ", So cho: " + soChoNgoi + ", Dong co: " + kieuDongCo;

    }
}
