package Baitap;

import java.util.Scanner;

public class Main {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    QuanLySinhVien ql = new QuanLySinhVien(sc);
    int chon = 0;
    do{
        System.out.println("QUAN LY SINH VIEN");
        System.out.println("1. Them sinh vien: ");
        System.out.println("2. Thong tin sinh vien: ");
        System.out.println("3. So luong sinh vien: ");
        System.out.println("4. Tim kiem sinh vien: ");
        System.out.println("5. Xoa sinh vien: ");
        System.out.println("6. Cap nhat sinh vien: ");
        System.out.println("0. Thoat ra");
        System.out.print("Ban chon so may: ");
        chon=sc.nextInt();
        sc.nextLine();
        switch (chon) {
            case 1:
                ql.nhapDanhSachSinhVien();
                break;
            case 2:
                ql.xuatDanhSachSinhVien();
                break;
            case 3:
                System.out.println("So luong sinh vien la: " +ql.demSV());
                break;
            case 4:
                System.out.println("Nhap ma sinh vien can tim: ");
                String maTim=sc.nextLine();
                ql.timKiemSinhVien(maTim);
                break;
            case 5:
                System.out.println("Nhap ma sinh vien can xoa: ");
                String maXoa=sc.nextLine();
                ql.xoaSinhVien(maXoa);
                break;
            case 6:
                System.out.println("Nhap ma sinh vien can cap nhat: ");
                String maCapNhat=sc.nextLine();
                ql.capNhatSinhVien(maCapNhat);
                break;
            case 0:
                System.out.println("Thoat ra");
                break;
            default:
                System.out.println("Lua chon khong hop le");
                break;
        }
    }while (chon!=0);  
    sc.close();//Dong Scanner    
    }
}
