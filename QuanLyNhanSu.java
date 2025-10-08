package NhanSu;

import java.util.ArrayList;

public class QuanLyNhanSu {
    private ArrayList<NhanVien> dsNhanVien = new ArrayList<>();

    public void themNhanVien(NhanVien nv) {
        dsNhanVien.add(nv);
    }

    public void hienThiDanhSach() {
        for (NhanVien nv: dsNhanVien) {
            System.out.println(nv);
        }
    }

    public double tinhTongLuong() {
        double tong = 0;
        for (NhanVien nv: dsNhanVien) {
            tong += nv.tinhLuong();
        }
        return  tong;
    }
}
