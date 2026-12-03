package com.example;

import java.util.ArrayList;

public class QuanLySinhVien {
    private ArrayList<SinhVien> ds = new ArrayList<>();
    public void themSV(SinhVien sv){
        ds.add(sv);
    }
    public int demSinhVien(){
        return ds.size();
    }
}
