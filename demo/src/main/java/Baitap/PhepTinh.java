package Baitap;

import java.util.Scanner;

public class PhepTinh {
    private int x, y;
    public PhepTinh(int x, int y){
        this.x=x;
        this.y=y;
    }
    int tinhTong(){
        return this.x + this.y;
    }
    void hienThi(){
        System.out.println(x +" " +y +" " +tinhTong() +" ");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PhepTinh pt1= new PhepTinh(sc.nextInt(), sc.nextInt());
        pt1.tinhTong();
        pt1.hienThi();
    }
}
