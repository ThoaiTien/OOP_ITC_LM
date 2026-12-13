package Baitap;

import java.util.ArrayList;
import java.util.Scanner;

import chuong2.SinhVien;

public class QuanLySinhVien {
    private Scanner sc;
    public QuanLySinhVien(Scanner sc){
        this.sc=sc;
    }
    private ArrayList<SinhVienNangCao> ds = new ArrayList<>();
    public void themSV(SinhVienNangCao sv){
        ds.add(sv);
    }
    public int demSV(){
        return ds.size();
   }
    public void nhapDanhSachSinhVien(){
        System.out.print("Nhap ma sinh vien: ");
        String maSV=sc.nextLine();
        System.out.print("Nhap ten sinh vien: ");
        String tenSV=sc.nextLine();
        System.out.print("Nhap tuoi sinh vien: ");
        int tuoi = sc.nextInt();
        sc.nextLine();
        System.out.print("Nhap diem trung binh: ");
        double dtb = sc.nextDouble();
        SinhVienNangCao sv = new SinhVienNangCao(maSV, tenSV, tuoi, dtb);
        themSV(sv);
        System.out.println("Them sinh vien thanh cong");
   }
    public void xuatDanhSachSinhVien(){
        if (ds.isEmpty()){
            System.out.println("Danh sach rong");
        }
        else{
            for (SinhVienNangCao sv : ds){
                sv.hienThiThongTin();
            }
        }
   }
    public void timKiemSinhVien(String maSV){
    boolean timThay=false;
        for (SinhVienNangCao sv :ds){
            if (sv.GetMaSV().equalsIgnoreCase(maSV)){
                sv.hienThiThongTin();
                timThay=true;
                break;
            }
        }
        if(!timThay){
            System.out.println("Khong tim thay sinh vien nay");
        }
   }
    public void xoaSinhVien(String maSV){
        boolean xoa=false;
        for (int i = 0; i<ds.size(); i++){
            if (ds.get(i).GetMaSV().equalsIgnoreCase(maSV)){
                ds.remove(i);
                xoa=true;
                System.out.println("Xoa sinh vien thanh cong");
                break;
            }
        }       
        if(!xoa){
            System.out.println("Sinh vien khong tim thay tren he thong nen khong xoa");
        }
    }
    public SinhVienNangCao timTheoMa(String maSV){
        for (SinhVienNangCao sv: ds){
            if (sv.GetMaSV().equalsIgnoreCase(maSV)){
                return sv;
            }
        }
        return null;
    }
    public void capNhatSinhVien(String maSV){
        SinhVienNangCao sv = timTheoMa(maSV);
        if (sv!=null){
            System.out.println("Nhap ho ten moi: ");
            String hoTen=sc.nextLine();
            System.out.println("Nhap tuoi moi: ");
            int tuoi = sc.nextInt();
            System.out.println("Nhap diem trung binh moi: ");
            double diem = sc.nextDouble();
            sc.nextLine();
            sv.setHoTen(hoTen);
            sv.setTuoi(tuoi);
            sv.setDiemTrungBinh(diem);
            System.out.println("Sinh vien duoc cap nhat thanh cong");
        }
        else{
            System.out.println("Khong tim thay sinh vien nay");
        }
    }
}
