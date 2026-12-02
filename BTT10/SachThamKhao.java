package BTT10;

import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        setThue(thue);
        tinhThanhTien();
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue >= 0) {
            this.thue = thue;
        } else {
            this.thue = 0;
        }
    }

    @Override
    public void tinhThanhTien() {
        thanhTien = soLuong * donGia + thue;
    }

    @Override
    public void Nhap(Scanner sc) {
        super.Nhap(sc);
        System.out.print("Nhap thue: ");
        setThue(sc.nextDouble());
        sc.nextLine();
        tinhThanhTien();
    }

    @Override
    public String toString() {
        return "SachThamKhao[" + super.toString() + ", thue=" + thue + ", thanhTien=" + thanhTien + "]";
    }
}
