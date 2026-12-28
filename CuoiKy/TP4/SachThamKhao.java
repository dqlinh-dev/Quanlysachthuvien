package CuoiKy.TP4;

import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tenSach, String ngayNhap, int namXuatBan, double donGia, int soLuong,
            String nhaXuatBan, double thue) {
        super(maSach, tenSach, ngayNhap, namXuatBan, donGia, soLuong, nhaXuatBan);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue < 0) {
            throw new IllegalArgumentException("Thue khong duoc am.");
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        while (true) {
            try {
                System.out.print("Nhap thue: ");
                setThue(Double.parseDouble(sc.nextLine()));
                break;
            } catch (NumberFormatException e) {
                System.out.println("Loi: Thue phai la so!");
            } catch (IllegalArgumentException e) {
                System.out.println("Loi: " + e.getMessage());
            }
        }
    }

    @Override
    public String toFileString() {
        return "STK;" + maSach + ";" + tenSach + ";" + ngayNhap + ";" + namXuatBan + ";"
                + donGia + ";" + soLuong + ";" + nhaXuatBan + ";" + thue;
    }

    @Override
    public String toString() {
        return "SachThamKhao[" + super.toString() + ", thue=" + thue + ", thanhTien=" + tinhThanhTien() + "]";
    }
}
