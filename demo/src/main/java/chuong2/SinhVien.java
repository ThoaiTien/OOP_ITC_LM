package chuong2;

import java.util.Scanner;

public class SinhVien {
    private int maSV;
    private String hoTen; 
    public SinhVien(){
        System.out.println("SinhVien");
    }
    public SinhVien(int maSV, String hoTen){
        this.maSV=maSV;
        this.hoTen=hoTen;
    }
    void nhap(){
        Scanner sc = new Scanner (System.in);
        maSV=sc.nextInt();
        sc.nextLine();
        hoTen= sc.nextLine();
    }
    void hienThi(){
        System.out.println("Ma SV:"+maSV);
        System.out.println("Ho ten: "+hoTen);
    }
    public static void main(String[] args) {
        SinhVien sv1 = new SinhVien();
        sv1.nhap();
        sv1.hienThi();
    }
}
