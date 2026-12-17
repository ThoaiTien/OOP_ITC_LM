package BaitapKeThuavaDaHinh;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyNhanVien {
    private Scanner sc;
    public QuanLyNhanVien(Scanner sc){
        this.sc=sc;
    }
    private ArrayList<NhanVien> ds = new ArrayList<>();
    public void themNV(NhanVien nv){
        ds.add(nv);
    }
    public void nhapDanhSachNhanVien(){
        System.out.println("1. Nhap nhan vien fulltime");
        System.out.println("2. Nhap nhan vien partime");
        System.out.print("Lua chon: ");
        int chon = sc.nextInt();
        sc.nextLine();
        switch (chon) {
            case 1:
                System.out.print("Ma nhan vien la: ");
                String maFT=sc.nextLine();
                System.out.print("Ho ten nhan vien la: ");
                String hoTenFT=sc.nextLine();
                System.out.print("Luong co ban cua nhan vien la: ");
                double luongCoBan = sc.nextDouble();
                sc.nextLine();
                System.out.print("Tien thuong cua nhan vien la: ");
                double tienThuong = sc.nextDouble();
                sc.nextLine();
                NhanVien nvft = new NhanVienFullTime(maFT, hoTenFT, luongCoBan, tienThuong);
                themNV(nvft);
                break;
            case 2:
                System.out.print("Ma nhan vien la: ");
                String maPT=sc.nextLine();
                System.out.print("Ho ten nhan vien la: ");
                String hoTenPT=sc.nextLine();
                System.out.print("So gio lam viec cua nhan vien: ");
                double soGio=sc.nextDouble();
                sc.nextLine();
                NhanVien nvpt = new NhanVienPartTime(maPT, hoTenPT, soGio);
                themNV(nvpt);
                break;
            default:
                System.out.println("Lua chon sai");
                break;
        }
    }
    public void hienThiDanhSach(){
        if (ds.isEmpty()){
            System.out.println("Danh sach rong");
            return;
        }

        for (NhanVien nv: ds){
            nv.hienThiThongTin();
            System.out.println("--------------------");
        }
    }
}
