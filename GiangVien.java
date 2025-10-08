package NhanSu;

public class GiangVien extends NhanVien{
    private int soTietDay;
    private double tienMotTiet;
    public GiangVien(String hoTen, int tuoi, double luongCoBan, int soTietDay, double tienMotTiet) {
        super(hoTen, tuoi, luongCoBan);
        this.soTietDay = soTietDay;
        this.tienMotTiet = tienMotTiet;
    }

    @Override
    public double tinhLuong() {
        return luongCoBan + soTietDay*tienMotTiet;
    }
}
