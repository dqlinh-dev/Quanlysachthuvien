package CuoiKy.TP3;

import java.util.ArrayList;
import java.util.Scanner;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    public int timViTri(String ma) {
        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).getMaSach().equalsIgnoreCase(ma)) {
                return i;
            }
        }
        return -1;
    }

    public Sach timKiemTheoMa(String ma) throws Exception {
        int vt = timViTri(ma);
        if (vt == -1) {
            throw new Exception("Khong tim thay sach co ma: " + ma);
        }
        return ds.get(vt);
    }

    public void themSach(Scanner sc) {
        try {
            System.out.print("Nhap ma sach: ");
            String ma = sc.nextLine();
            if (ma.trim().isEmpty()) {
                throw new IllegalArgumentException("Ma sach khong duoc de trong.");
            }
            if (timViTri(ma) != -1) {
                throw new Exception("Ma sach '" + ma + "' da ton tai.");
            }

            System.out.println("1. Sach giao khoa");
            System.out.println("2. Sach tham khao");
            System.out.print("Chon loai sach: ");
            int loai = Integer.parseInt(sc.nextLine());

            Sach s;
            if (loai == 1) {
                s = new SachGiaoKhoa();
            } else if (loai == 2) {
                s = new SachThamKhao();
            } else {
                throw new IllegalArgumentException("Loai sach khong hop le (chi chon 1 hoac 2).");
            }

            s.setMaSach(ma);
            s.nhap(sc);
            ds.add(s);
            System.out.println("Da them sach thanh cong.");
        } catch (NumberFormatException e) {
            System.out.println("Loi: Vui long nhap so hop le.");
        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    public void suaSach(Scanner sc) {
        try {
            System.out.print("Nhap ma sach can sua: ");
            Sach s = timKiemTheoMa(sc.nextLine());
            s.nhap(sc);
            System.out.println("Da cap nhat sach thanh cong.");
        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    public void xoaSach(Scanner sc) {
        try {
            System.out.print("Nhap ma sach can xoa: ");
            Sach s = timKiemTheoMa(sc.nextLine());
            ds.remove(s);
            System.out.println("Da xoa sach thanh cong.");
        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    public void timSach(Scanner sc) {
        try {
            System.out.print("Nhap ma sach can tim: ");
            Sach s = timKiemTheoMa(sc.nextLine());
            System.out.println("Ket qua tim kiem: " + s);
        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    public void hienThi() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach sach dang trong.");
            return;
        }
        System.out.println("Danh sach cac cuon sach:");
        for (Sach s : ds) {
            System.out.println(s);
        }
    }

    public void thongKeTongTien() {
        double tongSGK = 0;
        double tongSTK = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                tongSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongSTK += s.tinhThanhTien();
            }
        }
        double tongTatCa = tongSGK + tongSTK;
        System.out.println("Tong thanh tien Sach Giao Khoa: " + tongSGK);
        System.out.println("Tong thanh tien Sach Tham Khao: " + tongSTK);
        System.out.println("Tong thanh tien tat ca sach: " + tongTatCa);
    }

    public void tinhTrungBinhDonGiaSTK() {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            System.out.println("Khong co sach tham khao trong danh sach.");
        } else {
            System.out.println("Trung binh cong don gia Sach Tham Khao: " + (tongDonGia / dem));
        }
    }

    public void xuatSGKTheoNXB(Scanner sc) {
        System.out.print("Nhap ten nha xuat ban can tim: ");
        String nxb = sc.nextLine();
        boolean timThay = false;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                System.out.println(s);
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay sach giao khoa cua nha xuat ban: " + nxb);
        }
    }
}
