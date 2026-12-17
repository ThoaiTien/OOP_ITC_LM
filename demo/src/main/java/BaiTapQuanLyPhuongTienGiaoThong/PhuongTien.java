package BaiTapQuanLyPhuongTienGiaoThong;

public abstract class PhuongTien {
    private String maPhuongTien;
    private String tenPhuongTien;
    private double giaTien;
    public PhuongTien(String maPhuongTien, String tenPhuongTien, double giaTien){
        this.maPhuongTien=maPhuongTien;
        this.tenPhuongTien=tenPhuongTien;
        setGiaTien(giaTien);
    }
    public String getMaPhuongTien(){
        return this.maPhuongTien;
    }
    public String getTenPhuongTien(){
        return this.tenPhuongTien;
    }
    public double getGiaTien(){
        return this.giaTien;
    }
    public void setGiaTien(double giaTien){
        if (giaTien>0){
            this.giaTien=giaTien;
        }
        else{
            System.out.println("So tien khong dung");
        }
    }
    public abstract double tinhPhiBaoTri();
    public void hienThiThongTin(){
        System.out.println("Ma phuong tien la: "+this.maPhuongTien);
        System.out.println("Ten phuong tien la: "+this.tenPhuongTien);
        System.out.println("Gia tien la: "+this.giaTien);
        System.out.println("Phi bao tri la: "+tinhPhiBaoTri());
    }
}
