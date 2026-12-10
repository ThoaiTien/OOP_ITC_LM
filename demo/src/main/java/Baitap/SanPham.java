package Baitap;

import java.util.Scanner;

public class SanPham {
    private String tenSP;
    private double donGiaSP;
    private double giamGiaSP;
    public SanPham(){

    }
    public SanPham(String tenSP, double donGiaSP, double giamGiaSP){
        this.tenSP=tenSP;
        this.donGiaSP=donGiaSP;
        this.giamGiaSP=giamGiaSP;
    }
    public SanPham(String tenSP, double donGiaSP){
        this.tenSP=tenSP;
        this.donGiaSP=donGiaSP;
    }
    public String GetTenSP(){
        return this.tenSP;
    }
    public double donGiaSP(){
        return this.donGiaSP;
    }
    public double giamGiaSP(){
        return this.giamGiaSP();
    }
    public void setDonGiaSP(double donGiaSP){
        this.donGiaSP=donGiaSP;
    }
    public void setGiamGiaSP(double giamGiaSP){
        this.giamGiaSP=giamGiaSP;
    }
    public void setTenSP(String tenSP){
        this.tenSP=tenSP;
    }
    
    private double getThueNhapKhau(){
        return (this.donGiaSP*10/100.0);
    }
    public void nhapSP(){
        Scanner sc = new Scanner(System.in);
        tenSP=sc.nextLine();
        donGiaSP=sc.nextDouble();
        giamGiaSP=sc.nextDouble();
    }
    public void xuatSP(){
        System.out.println("Ten san pham la: "+tenSP);
        System.out.println("Don gia san pham la: "+donGiaSP);
        System.out.println("Giam gia san pham la: "+giamGiaSP);
        System.out.println("Thue Nhap khau cua san pham la: "+getThueNhapKhau());
    }
    public static void main(String[] args) {
        SanPham sp1 = new SanPham();
        SanPham sp2 = new SanPham();
        sp1.nhapSP();
        sp2.nhapSP();
        sp1.xuatSP();
        sp2.xuatSP();
        SanPham sp3 = new SanPham("HUSUhuahud", 15000);
        sp3.xuatSP();
    }
}
