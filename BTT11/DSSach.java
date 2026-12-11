package BTT11;

import java.util.ArrayList;
import java.util.Scanner;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    public int timViTri(String ma) {
        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).getMaSach().equals(ma)) {
                return i;
            }
        }
        return -1;
    }

    public void themSach(Sach s) {
        if (s == null || timViTri(s.getMaSach()) != -1) {
            System.out.println("Ma sach da ton tai hoac sach khong hop le.");
            return;
        }
        ds.add(s);
        System.out.println("Da them sach.");
    }

    public void themSach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        SachThamKhao stk = new SachThamKhao(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, thue);
        themSach(stk);
    }

    public void themSach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan,
            String tinhTrangMoiCu) {
        SachGiaoKhoa sgk = new SachGiaoKhoa(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, tinhTrangMoiCu);
        themSach(sgk);
    }

    public void themMoi(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        String ma = sc.nextLine();
        if (timViTri(ma) != -1) {
            System.out.println("Ma sach da ton tai.");
            return;
        }

        System.out.print("Nhap ngay nhap: ");
        String ngay = sc.nextLine();
        System.out.print("Nhap don gia: ");
        double gia = sc.nextDouble();
        System.out.print("Nhap so luong: ");
        int sl = sc.nextInt();
        sc.nextLine();
        System.out.print("Nhap nha xuat ban: ");
        String nxb = sc.nextLine();

        System.out.println("1. Sach giao khoa");
        System.out.println("2. Sach tham khao");
        System.out.print("Chon loai sach: ");
        int loai = sc.nextInt();
        sc.nextLine();

        if (loai == 1) {
            System.out.print("Nhap tinh trang (moi/cu): ");
            String tinhTrang = sc.nextLine();
            themSach(ma, ngay, gia, sl, nxb, tinhTrang);
        } else {
            System.out.print("Nhap thue: ");
            double thue = sc.nextDouble();
            sc.nextLine();
            themSach(ma, ngay, gia, sl, nxb, thue);
        }
    }

    public void xoa(Scanner sc) {
        System.out.print("Nhap ma sach can xoa: ");
        int vt = timViTri(sc.nextLine());
        if (vt == -1) {
            System.out.println("Khong tim thay sach.");
            return;
        }

        ds.remove(vt);
        System.out.println("Da xoa sach.");
    }

    public void capNhat(Scanner sc) {
        System.out.print("Nhap ma sach can cap nhat: ");
        int vt = timViTri(sc.nextLine());
        if (vt == -1) {
            System.out.println("Khong tim thay sach.");
            return;
        }

        ds.get(vt).Nhap(sc);
        System.out.println("Da cap nhat sach.");
    }

    public void hienThi() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach trong.");
            return;
        }
        for (Sach s : ds) {
            System.out.println(s);
        }
    }

    public void thongKe() {
        int demSGK = 0;
        int demSGKMoi = 0;
        int demSGKCu = 0;
        double tongTienSGK = 0;
        int demSTK = 0;
        double tongThueSTK = 0;
        double tongTienSTK = 0;

        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                SachGiaoKhoa sgk = (SachGiaoKhoa) s;
                demSGK++;
                if (sgk.getTinhTrang() != null && sgk.getTinhTrang().equalsIgnoreCase("moi")) {
                    demSGKMoi++;
                } else {
                    demSGKCu++;
                }
                tongTienSGK += sgk.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                SachThamKhao stk = (SachThamKhao) s;
                demSTK++;
                tongThueSTK += stk.getThue();
                tongTienSTK += stk.tinhThanhTien();
            }
        }

        System.out.println("Sach giao khoa: " + demSGK + " cuon (moi: " + demSGKMoi + ", cu: " + demSGKCu
                + "), tong thanh tien = " + tongTienSGK);
        System.out.println("Sach tham khao: " + demSTK + " cuon, tong thue = " + tongThueSTK + ", tong thanh tien = "
                + tongTienSTK);
    }

    public double tinhTongTien() {
        double tong = 0;
        for (Sach s : ds) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }
}
