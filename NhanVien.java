package NhanSu;

public abstract class NhanVien {
    protected String hoTen;
    protected int tuoi;
    protected double luongCoBan;

    public NhanVien(String hoTen, int tuoi, double luongCoBan) {
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.luongCoBan = luongCoBan;
    }

    public abstract double tinhLuong();

    @Override
    public String toString() {
        return "Ho ten: " + hoTen + ", Tuoi: " + tuoi + ", Luong: " + tinhLuong();
    }
}
