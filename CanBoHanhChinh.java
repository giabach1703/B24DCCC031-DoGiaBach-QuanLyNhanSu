package NhanSu;

public class CanBoHanhChinh extends NhanVien{
    private int soNgayLam;
    private double phuCap;
    public CanBoHanhChinh(String hoTen, int tuoi, double luongCoBan, int soNgayLam, double phuCap) {
        super(hoTen, tuoi, luongCoBan);
        this.soNgayLam = soNgayLam;
        this.phuCap = phuCap;
    }

    @Override
    public double tinhLuong() {
        return luongCoBan + soNgayLam*100000 + phuCap;
    }
}
