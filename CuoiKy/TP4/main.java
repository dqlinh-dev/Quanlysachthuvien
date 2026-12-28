package CuoiKy.TP4;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ql = new DSSach();
        String tenFile = "D:/BAITAP/Quanlysachthuvien/CuoiKy/TP4/SACH.TXT";
        int chon = -1;

        do {
            try {
                System.out.println("\n===== QUAN LY THU VIEN =====");
                System.out.println("1. Them sach");
                System.out.println("2. Hien thi danh sach");
                System.out.println("3. Tim kiem sach theo ma");
                System.out.println("4. Sua sach");
                System.out.println("5. Xoa sach");
                System.out.println("6. Thong ke tong tien tung loai va tat ca sach");
                System.out.println("7. Tinh trung binh don gia sach tham khao");
                System.out.println("8. Xuat sach giao khoa theo nha xuat ban");
                System.out.println("9. Ghi danh sach ra file SACH.TXT");
                System.out.println("10. Doc danh sach tu file SACH.TXT");
                System.out.println("0. Thoat");
                System.out.print("Chon chuc nang: ");
                chon = Integer.parseInt(sc.nextLine());

                switch (chon) {
                    case 1:
                        ql.themSach(sc);
                        break;
                    case 2:
                        ql.hienThi();
                        break;
                    case 3:
                        ql.timSach(sc);
                        break;
                    case 4:
                        ql.suaSach(sc);
                        break;
                    case 5:
                        ql.xoaSach(sc);
                        break;
                    case 6:
                        ql.thongKeTongTien();
                        break;
                    case 7:
                        ql.tinhTrungBinhDonGiaSTK();
                        break;
                    case 8:
                        ql.xuatSGKTheoNXB(sc);
                        break;
                    case 9:
                        ql.ghiFile(tenFile);
                        break;
                    case 10:
                        ql.docFile(tenFile);
                        break;
                    case 0:
                        System.out.println("Thoat chuong trinh.");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so nguyen cho menu!");
            }
        } while (chon != 0);

        sc.close();
    }
}
