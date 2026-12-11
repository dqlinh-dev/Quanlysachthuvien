package BTT11;

import java.util.Scanner;

public class thuvien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();
        int chon;

        do {
            System.out.println("\n1. Them moi sach");
            System.out.println("2. Hien thi danh sach");
            System.out.println("3. Cap nhat sach");
            System.out.println("4. Xoa sach");
            System.out.println("5. Thong ke theo loai sach");
            System.out.println("6. Tinh tong tien tat ca sach");
            System.out.println("7. Thoat");
            System.out.print("Chon: ");
            chon = sc.nextInt();
            sc.nextLine();

            switch (chon) {
                case 1:
                    ds.themMoi(sc);
                    break;
                case 2:
                    ds.hienThi();
                    break;
                case 3:
                    ds.capNhat(sc);
                    break;
                case 4:
                    ds.xoa(sc);
                    break;
                case 5:
                    ds.thongKe();
                    break;
                case 6:
                    System.out.println("Tong tien tat ca sach trong thu vien: " + ds.tinhTongTien());
                    break;
                case 7:
                    System.out.println("Thoat chuong trinh.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le.");
            }
        } while (chon != 7);

        sc.close();
    }
}
