package CuoiKy.TP1;

import java.util.Scanner;

public class Sach {
    private String maSach, tenSach;
    private String ngayNhap;
    private double donGia;
    private int soLuong;
    private String nhaXuatBan;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        setMaSach(maSach);
        setTenSach(tenSach);
        setNgayNhap(ngayNhap);
        setDonGia(donGia);
        setSoLuong(soLuong);
        setNhaXuatBan(nhaXuatBan);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public String getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(String ngayNhap) {
        this.ngayNhap = ngayNhap;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia >= 0) {
            this.donGia = donGia;
        } else {
            this.donGia = 0;
        }
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong >= 0) {
            this.soLuong = soLuong;
        } else {
            this.soLuong = 0;
        }
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    public void Nhap(Scanner sc) {
        System.out.print("Nhap ma Sach: ");
        setMaSach(sc.nextLine());
        System.out.print("Nhap ten ma Sach: ");
        setTenSach(sc.nextLine());
        System.out.print("NgayNhap Sach: ");
        setNgayNhap(sc.nextLine());
        System.out.print("SoLuong Sach: ");
        setSoLuong(Integer.parseInt(sc.nextLine()));
        System.out.print("Don gia Sach: ");
        setDonGia(Double.parseDouble(sc.nextLine()));
        System.out.print("Nha xuat ban: ");
        setNhaXuatBan(sc.nextLine());
    }

    public void Xuat() {
        System.out.println("THONG TIN SACH");
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ten Sach: " + tenSach);
        System.out.println("Ngay nhap: " + ngayNhap);
        System.out.println("So luong: " + soLuong);
        System.out.println("Don Gia: " + donGia);
        System.out.println("Nha xuat ban: " + nhaXuatBan);
    }
}
