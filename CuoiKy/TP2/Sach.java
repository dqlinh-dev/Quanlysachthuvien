package CuoiKy.TP2;

import java.util.Scanner;

public abstract class Sach implements ITinhThanhTien {
    protected String maSach, tenSach;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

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

    @Override
    public String toString() {
        return "maSach=" + maSach + ", ngayNhap=" + ngayNhap + ", donGia=" + donGia + ", soLuong=" + soLuong
                + ", nhaXuatBan=" + nhaXuatBan;
    }
}
