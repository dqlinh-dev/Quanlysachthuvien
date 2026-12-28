package CuoiKy.TP4;

import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tenSach, String ngayNhap, int namXuatBan, double donGia, int soLuong,
            String nhaXuatBan, String tinhTrang) {
        super(maSach, tenSach, ngayNhap, namXuatBan, donGia, soLuong, nhaXuatBan);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang == null || (!tinhTrang.equalsIgnoreCase("moi") && !tinhTrang.equalsIgnoreCase("cu"))) {
            throw new IllegalArgumentException("Tinh trang chi duoc nhap 'moi' hoac 'cu'.");
        }
        this.tinhTrang = tinhTrang.trim();
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang != null && tinhTrang.equalsIgnoreCase("moi")) {
            return soLuong * donGia;
        }
        return soLuong * donGia * 0.5;
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        while (true) {
            try {
                System.out.print("Nhap tinh trang (moi/cu): ");
                setTinhTrang(sc.nextLine());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Loi: " + e.getMessage());
            }
        }
    }

    @Override
    public String toFileString() {
        return "SGK;" + maSach + ";" + tenSach + ";" + ngayNhap + ";" + namXuatBan + ";"
                + donGia + ";" + soLuong + ";" + nhaXuatBan + ";" + tinhTrang;
    }

    @Override
    public String toString() {
        return "SachGiaoKhoa[" + super.toString() + ", tinhTrang=" + tinhTrang + ", thanhTien=" + tinhThanhTien() + "]";
    }
}
