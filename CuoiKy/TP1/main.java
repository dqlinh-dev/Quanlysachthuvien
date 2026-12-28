package CuoiKy.TP1;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Sach s = new Sach();
        s.Nhap(sc);
        s.Xuat();
        sc.close();
    }

}
