package Baitap;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;

public class QuanLyDanhSachHoTen {
    static ArrayList<String> ds = new ArrayList<>();
    static Scanner sc= new Scanner(System.in);
    public static  void nhapDanhSach(){
        System.out.println("Nhap so luong:");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i<n; i++){
            System.out.println("Nhap ho ten nguoi thu" +(i+1) +": ");
            String hoTen=sc.nextLine();
            ds.add(hoTen);
        }
    }
    public static void xuatDanhSach(){
        if (ds.isEmpty()){
            System.out.println("Danh sach rong");
            return;
        }
        for (String x: ds){
            System.out.println(x);
        }
    }
    public static  void xuatDanhSachNgauNhien(){
        Collections.shuffle(ds);
        xuatDanhSach();
    }
    public static  void sapXepGiamDan(){
        Collections.sort(ds);
        Collections.reverse(ds);
        xuatDanhSach();
    }
    public static void timVaXoa(){
        System.out.println("Nhap ho ten can xoa: ");
        String hoTen = sc.nextLine();
        for (String x :ds){
            if (x.equalsIgnoreCase(hoTen)){
                ds.remove(x);
                System.out.println("Da xoa thanh cong");
                break;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int chon;
        do{
            System.out.println("Quan ly ho ten");
            System.out.println("1. Nhap danh sach ho ten:");
            System.out.println("2. Xuat danh sach");
            System.out.println("3. Xuat danh sach ngau nhien");
            System.out.println("4. Sap xep giam dan");
            System.out.println("5. Tim va xoa ho ten");
            System.out.println("6. Ket thuc");
            chon = sc.nextInt();
            sc.nextLine();
            switch (chon) {
                case 1:
                    nhapDanhSach();
                    break;
                case 2:
                    xuatDanhSach();
                    break;
                case 3:
                    xuatDanhSachNgauNhien();
                    break;
                case 4:
                    sapXepGiamDan();
                    break;
                case 5:
                    timVaXoa();
                    break;
                case 6:
                    System.out.println("Ket thuc chuong trinh");
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
                    break;
            }
        }while (chon!=6);
    }
}
