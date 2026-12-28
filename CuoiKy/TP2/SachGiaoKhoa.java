package CuoiKy.TP2;

import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tenSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan,
            String tinhTrang) {
        super(maSach, tenSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang != null && tinhTrang.equalsIgnoreCase("moi"))
            return soLuong * donGia;
        else
            return soLuong * donGia * 0.5;
    }

    @Override
    public void Nhap(Scanner sc) {
        super.Nhap(sc);
        System.out.print("Nhap tinh trang (moi/cu): ");
        setTinhTrang(sc.nextLine());
    }

    @Override
    public String toString() {
        return "SachGiaoKhoa[" + super.toString() + ", tinhTrang=" + tinhTrang + ", thanhTien=" + tinhThanhTien() + "]";
    }
}