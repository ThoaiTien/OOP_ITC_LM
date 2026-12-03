package com.example;

public class Main {
    public static void main(String[] args) {
        SinhVien sv1 = new SinhVien("001", "Long Thoai Tien", 25, 8.5);
        SinhVien sv2 = new SinhVien("002", "Long Thoai Vi", 23, 8.5);
        SinhVien sv3 = new SinhVien("003", "Long Thoai Thu", 21, 8.5);
        QuanLySinhVien ql = new QuanLySinhVien();
        ql.themSV(sv1);
        ql.themSV(sv2);
        ql.themSV(sv3);
        System.out.println("Tong sinh vien: "+ql.demSinhVien());
    }
}