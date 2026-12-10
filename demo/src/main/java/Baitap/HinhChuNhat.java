package Baitap;

import java.util.Scanner;

public class HinhChuNhat {
    int dai, rong;
    public HinhChuNhat(){
        dai = 0;
        rong = 0;
    }
    public HinhChuNhat(int dai, int rong){
        this.dai=dai;
        this.rong=rong;
    }
    void nhaphcn(){
        Scanner sc = new Scanner(System.in);
        this.dai=sc.nextInt();
        this.rong=sc.nextInt();
    }
    int dienTich(){
        return this.dai*this.rong;
    }
    void isSquare(){
        if (this.dai == this.rong){
            System.out.println("Ban Vua Nhap Hinh Vuong");
        }
        else{
            System.out.println("Ban Vua Nhap Hinh Chu Nhat");
        }
    }
    void xuatHCN(){
        System.out.println(dai +" " +rong +" " +dienTich() +" ");
    }
    public static void main(String[] args) {
        HinhChuNhat hcn = new HinhChuNhat();
        hcn.nhaphcn();
        hcn.xuatHCN();
        hcn.isSquare();

    }
}
