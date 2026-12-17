package BaitapKeThuavaDaHinh;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== DANH SACH NHAN VIEN ===");
        QuanLyNhanVien ql = new QuanLyNhanVien(sc);
        int chon;
        do{
            System.out.println("1. Nhap nhan vien: ");
            System.out.println("2. Hien thi thong tin nhan vien: ");
            System.out.println("0. Thoat ra: ");
            System.out.print("Lua chon: ");
            chon=sc.nextInt();
            sc.nextLine();
            switch (chon) {
                case 1:
                    ql.nhapDanhSachNhanVien();
                    break;
                case 2:
                    ql.hienThiDanhSach();
                    break;
                case 0:{
                    System.out.println("Thoat chuong trinh");
                    break;
                }
                default:
                    System.out.println("Khong co lua chon nay");
            }
        }while (chon!=0);

    }
}
