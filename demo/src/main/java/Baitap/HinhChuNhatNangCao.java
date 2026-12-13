package Baitap;

import java.util.Scanner;

public class HinhChuNhatNangCao {
    private double chieuDai;
    private double chieuRong;
    public HinhChuNhatNangCao(){
        this.chieuDai=1.0;
        this.chieuRong=1.0;
    }
    public HinhChuNhatNangCao(double chieuDai, double chieuRong){
        setChieuDai(chieuDai);
        setChieuRong(chieuRong);
    }
    public double GetChieuDai(){
        return this.chieuDai;
    }
    public double GetChieuRong(){
        return this.chieuRong;
    }
    public void setChieuDai(double chieuDai){
        if (chieuDai >0){
            this.chieuDai=chieuDai;
        }
        else{
            System.out.println("Nhap sai gia tri, khong nhan");
        }
    }
    public void setChieuRong(double chieuRong){
        if (chieuRong >0){
            this.chieuRong=chieuRong;
        }
        else{
            System.out.println("Nhap sai gia tri, khong nhan");
        }
    }
    public void tinhChuVi(){
       double chuVi=0;
       chuVi=(this.chieuDai+this.chieuRong)*2;
       System.out.println("Chu vi hinh chu nhat la: "+chuVi);
    }
    public void tinhdienTich(){
       double dienTich=0;
       dienTich=(this.chieuDai*this.chieuRong);
       System.out.printf("Dien tich hinh chu nhat la: %.2f", dienTich);
       System.out.println();
    }
    public boolean kiemTraHinhVuong(){
        return this.chieuDai==this.chieuRong;
    }
    public void xuatHCN(){
        System.out.println("chieu Dai la: "+this.chieuDai +" "+"chieu Rong la: "+this.chieuRong);
    } 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HinhChuNhatNangCao hcn1 = new HinhChuNhatNangCao(sc.nextDouble(),sc.nextDouble());
        hcn1.xuatHCN();
        hcn1.tinhChuVi();
        hcn1.tinhdienTich();
        System.out.println(hcn1.kiemTraHinhVuong());
    }
}