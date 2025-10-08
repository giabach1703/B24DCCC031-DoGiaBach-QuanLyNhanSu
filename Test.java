package NhanSu;

public class Test {
    public static void main(String[] args) {
        QuanLyNhanSu ql = new QuanLyNhanSu();

        ql.themNhanVien(new GiangVien("Nguyen Van B", 30, 5000000, 80, 100000));
        ql.themNhanVien(new CanBoHanhChinh("Tran Thi A",  25, 5000000,22, 1000000));

        ql.hienThiDanhSach();
        System.out.println("Tong luong nhan vien: " + ql.tinhTongLuong());
    }
}
