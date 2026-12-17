package BaitapKeThuavaDaHinh;

public class NhanVienFullTime extends NhanVien {
    private double luongCoBan;
    private double tienThuong;
    public NhanVienFullTime(String maNV, String hoTen, double luongCoBan, double tienThuong){
        super(maNV, hoTen);
        setLuongCoBan(luongCoBan);
        this.tienThuong=tienThuong;
    }
    public double getLuongCoBan(){
        return this.luongCoBan;
    }
    public void setLuongCoBan(double luongCoBan){
        if (luongCoBan>0){
            this.luongCoBan=luongCoBan;
        }
        else{
            System.out.println("Luong co ban khong dung");
        }
    }
    @Override
    public double tinhLuong(){
        return this.tienThuong + this.luongCoBan;
    }

}
