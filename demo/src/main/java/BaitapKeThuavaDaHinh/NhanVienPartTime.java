package BaitapKeThuavaDaHinh;

public class NhanVienPartTime extends NhanVien{
    private double soGioLam;

    public NhanVienPartTime (String maNV, String hoTen, double soGioLam){
        super(maNV, hoTen);
        this.soGioLam=soGioLam;
    }
    public double getSoGioLam(){
        return this.soGioLam;
    }
    public void setSoGioLam(double soGioLam){
        if(soGioLam>0){
            this.soGioLam=soGioLam;
        }
    }
    @Override
    public double tinhLuong(){
        return soGioLam*30000;
    }

}
