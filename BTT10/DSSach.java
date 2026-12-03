package BTT10;

import java.util.Scanner;

public class DSSach {
    private Sach[] ds = new Sach[100];
    private int n = 0;

    public int timViTri(String ma) {
        for (int i = 0; i < n; i++) {
            if (ds[i].getMaSach().equals(ma)) {
                return i;
            }
        }
        return -1;
    }

    public void themMoi(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        String ma = sc.nextLine();
        if (timViTri(ma) != -1) {
            System.out.println("Ma sach da ton tai.");
            return;
        }

        System.out.println("1. Sach giao khoa");
        System.out.println("2. Sach tham khao");
        System.out.print("Chon loai sach: ");
        int loai = sc.nextInt();
        sc.nextLine();

        Sach s;
        if (loai == 1) {
            s = new SachGiaoKhoa();
        } else {
            s = new SachThamKhao();
        }
        s.setMaSach(ma);
        s.Nhap(sc);

        ds[n] = s;
        n++;
        System.out.println("Da them sach.");
    }

    public void xoa(Scanner sc) {
        System.out.print("Nhap ma sach can xoa: ");
        int vt = timViTri(sc.nextLine());
        if (vt == -1) {
            System.out.println("Khong tim thay sach.");
            return;
        }

        for (int i = vt; i < n - 1; i++) {
            ds[i] = ds[i + 1];
        }
        n--;
        System.out.println("Da xoa sach.");
    }

    public void capNhat(Scanner sc) {
        System.out.print("Nhap ma sach can cap nhat: ");
        int vt = timViTri(sc.nextLine());
        if (vt == -1) {
            System.out.println("Khong tim thay sach.");
            return;
        }

        ds[vt].Nhap(sc);
        System.out.println("Da cap nhat sach.");
    }

    public void hienThi() {
        if (n == 0) {
            System.out.println("Danh sach trong.");
            return;
        }
        for (int i = 0; i < n; i++) {
            System.out.println(ds[i]);
        }
    }

    public void thongKe() {
        int demSGK = 0;
        double tongTienSGK = 0;
        int demSTK = 0;
        double tongTienSTK = 0;

        for (int i = 0; i < n; i++) {
            if (ds[i] instanceof SachGiaoKhoa) {
                demSGK++;
                tongTienSGK += ds[i].tinhThanhTien();
            } else {
                demSTK++;
                tongTienSTK += ds[i].tinhThanhTien();
            }
        }

        System.out.println("Sach giao khoa: " + demSGK + " cuon, tong thanh tien = " + tongTienSGK);
        System.out.println("Sach tham khao: " + demSTK + " cuon, tong thanh tien = " + tongTienSTK);
    }
}
