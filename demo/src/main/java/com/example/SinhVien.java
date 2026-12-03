package com.example;

public class SinhVien {
    private String maSV;
    private String hoTen;
    private int tuoi;
    private double diem;

    SinhVien(String maSV, String hoTen, int tuoi, double diem){
        this.maSV=maSV;
        this.hoTen=hoTen;
        setTuoi(tuoi);
        setDiem(diem);
    }
    //Getter: lay du lieu ra
    //Setter: Thay doi du lieu
    public String GetMaSV(){
        return maSV;
    }
    public String GethoTen(){
        return hoTen;
    }
    public int Gettuoi(){
        return tuoi;
    }
    public double Getdiem(){
        return diem;
    }
    public void setTuoi(int tuoi){
        if (tuoi > 0){
            this.tuoi=tuoi;
        }
    }
    public void setDiem(double diem){
        if (diem >= 0 && diem <=10){
            this.diem=Getdiem();
        }
    }
    public String xepLoai() {
        if (diem >=9){
            return "Xuat Sac";
        }
        else if (diem >= 8){
            return "Gioi";
        }
        else if (diem >=6.5){
            return "Kha";
        }
        else if (diem>=5){
            return "Trung binh";
        }
        return "Yeu";
    }
    public void hienThi(){
        System.out.println("Ma SV la: " +maSV);
        System.out.println("ho Ten la: "+hoTen);
        System.out.println("Tuoi la: "+tuoi);
        System.out.println("Diem la: "+diem);
        System.out.println("Xep loai hoc luc: " +xepLoai());
    }
}
