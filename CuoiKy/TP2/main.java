package CuoiKy.TP2;

import java.util.*;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> danhsach = new ArrayList<>();
        int choice;
        do {
            System.out.println("Chon loai sach: 1) Sach giao khoa  2) Sach tham khao  0) Ket Thuc");
            choice = Integer.parseInt(sc.nextLine());
            if (choice == 1) {
                Sach s1 = new SachGiaoKhoa();
                s1.Nhap(sc);
                danhsach.add(s1);
            } else if (choice == 2) {
                Sach s2 = new SachThamKhao();
                s2.Nhap(sc);
                danhsach.add(s2);
            }
        } while (choice != 0);

        double tongTien = 0;
        System.out.println("\nDanh sach cac cuon sach:");
        for (Sach s : danhsach) {
            System.out.println(s);
            tongTien += s.tinhThanhTien();
        }
        System.out.println("Tong tien tat ca sach: " + tongTien);

        sc.close();
    }
}
