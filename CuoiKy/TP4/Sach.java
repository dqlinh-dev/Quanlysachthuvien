package CuoiKy.TP4;

import java.time.Year;
import java.util.Scanner;

public abstract class Sach implements ITinhTien {
    protected String maSach;
    protected String tenSach;
    protected String ngayNhap;
    protected int namXuatBan;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, String ngayNhap, int namXuatBan, double donGia, int soLuong,
            String nhaXuatBan) {
        setMaSach(maSach);
        setTenSach(tenSach);
        setNgayNhap(ngayNhap);
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
        setNhaXuatBan(nhaXuatBan);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma sach khong duoc de trong.");
        }
        this.maSach = maSach.trim();
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        if (tenSach == null || tenSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ten sach khong duoc de trong.");
        }
        this.tenSach = tenSach.trim();
    }

    public String getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(String ngayNhap) {
        this.ngayNhap = ngayNhap;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        int currentYear = Year.now().getValue();
        if (namXuatBan <= 0 || namXuatBan > currentYear) {
            throw new IllegalArgumentException("Nam xuat ban khong hop le (phai > 0 va <= " + currentYear + ").");
        }
        this.namXuatBan = namXuatBan;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia < 0) {
            throw new IllegalArgumentException("Don gia khong duoc am.");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong < 0) {
            throw new IllegalArgumentException("So luong khong duoc am.");
        }
        this.soLuong = soLuong;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    public void nhap(Scanner sc) {
        while (true) {
            try {
                System.out.print("Nhap ten sach: ");
                setTenSach(sc.nextLine());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Loi: " + e.getMessage());
            }
        }

        System.out.print("Nhap ngay nhap: ");
        setNgayNhap(sc.nextLine());

        while (true) {
            try {
                System.out.print("Nhap nam xuat ban: ");
                setNamXuatBan(Integer.parseInt(sc.nextLine()));
                break;
            } catch (NumberFormatException e) {
                System.out.println("Loi: Nam xuat ban phai la so nguyen!");
            } catch (IllegalArgumentException e) {
                System.out.println("Loi: " + e.getMessage());
            }
        }

        while (true) {
            try {
                System.out.print("Nhap so luong: ");
                setSoLuong(Integer.parseInt(sc.nextLine()));
                break;
            } catch (NumberFormatException e) {
                System.out.println("Loi: So luong phai la so nguyen!");
            } catch (IllegalArgumentException e) {
                System.out.println("Loi: " + e.getMessage());
            }
        }

        while (true) {
            try {
                System.out.print("Nhap don gia: ");
                setDonGia(Double.parseDouble(sc.nextLine()));
                break;
            } catch (NumberFormatException e) {
                System.out.println("Loi: Don gia phai la so!");
            } catch (IllegalArgumentException e) {
                System.out.println("Loi: " + e.getMessage());
            }
        }

        System.out.print("Nhap nha xuat ban: ");
        setNhaXuatBan(sc.nextLine());
    }

    public abstract String toFileString();

    @Override
    public String toString() {
        return "maSach=" + maSach + ", tenSach=" + tenSach + ", ngayNhap=" + ngayNhap
                + ", namXuatBan=" + namXuatBan + ", donGia=" + donGia + ", soLuong=" + soLuong
                + ", nhaXuatBan=" + nhaXuatBan;
    }
}
