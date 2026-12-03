package com.example;

public class Main {
    public static void main(String[] args) {
        SinhVien sv1 = new SinhVien("001", "Long Thoai Tien", 25, 8.5);
        System.out.println(sv1.GetMaSV());
        sv1.GethoTen();
        sv1.Getdiem();
        sv1.Gettuoi();
        sv1.hienThi();
    }
}