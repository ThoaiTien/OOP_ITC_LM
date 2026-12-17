package BaitapKeThuavaDaHinh;

public abstract class NhanVien {
    private String maNV;
    private String hoTen;

    public NhanVien (String maNV, String hoTen){
        this.maNV=maNV;
        this.hoTen=hoTen;
    }
    public String getMaNV(){
        return this.maNV;
    }
    public String getHoTen(){
        return this.hoTen;
    }
    
    public void setMaNV(String maNV){
        this.maNV=maNV;
    }
    public void setHoTen(String hoTen){
        this.hoTen=hoTen;
    }
    
    public abstract double tinhLuong();
    public void hienThiThongTin(){
        System.out.println("Ma NV la : "+maNV);
        System.out.println("Ho ten NV la: "+hoTen);
        System.out.println("Luong la:"+tinhLuong());
    }
}
