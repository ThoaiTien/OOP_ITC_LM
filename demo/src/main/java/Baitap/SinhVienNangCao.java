package Baitap;

import java.util.ArrayList;
import java.util.Scanner;

public class SinhVienNangCao {
    private String maSV;
    private String hoTen;
    private int tuoi;
    private double diemTrungBinh;

    public SinhVienNangCao(){
    }
    public SinhVienNangCao(String maSV, String hoTen, int tuoi, double diemTrungBinh){
        this.maSV=maSV;
        this.hoTen=hoTen;
        setTuoi(tuoi);;
        setDiemTrungBinh(diemTrungBinh);;
    }
    public String GetMaSV(){
        return this.maSV;
    }
    public String GetHoTen(){
        return this.hoTen;
    }
    public int GetTuoi(){
        return this.tuoi;
    }
    public double GetDiemTrungBinh(){
        return this.diemTrungBinh;
    }
    public void setHoTen(String hoTen){
        this.hoTen=hoTen;
    }
    public void setTuoi(int tuoi){
        if (tuoi>=18&&tuoi<=100){
            this.tuoi=tuoi;
        }
        else{
            System.out.println("Bao loi");
        }
    }
    public void setDiemTrungBinh(double diemTrungBinh) {
        if (diemTrungBinh>=0.0 && diemTrungBinh<=10.0){
            this.diemTrungBinh = diemTrungBinh;
        }
    }
    public String xepLoaiHocLuc(){
        if (diemTrungBinh>=8){
            return "Gioi";
        }
        else if(diemTrungBinh>=6.5){
            return "Kha";
        }
        else if(diemTrungBinh>=5){
            return "Trung binh";
        }
        return "Yeu";
    }
    public void hienThiThongTin(){
        System.out.println(maSV +" " +hoTen +" " +tuoi +" " +diemTrungBinh +" ");
    } 

    public static void main(String[] args) {
        ArrayList<SinhVienNangCao> ds = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
    }
}
