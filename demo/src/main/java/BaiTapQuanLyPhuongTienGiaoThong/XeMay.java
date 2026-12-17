package BaiTapQuanLyPhuongTienGiaoThong;

public class XeMay extends PhuongTien {
    private int dungTichXiLanh;
    public XeMay(String maPhuongTien, String tenPhuongTien, double giaTien, int dungTichXiLanh){
        super(maPhuongTien, tenPhuongTien, giaTien);
        this.dungTichXiLanh=dungTichXiLanh;
    }
    public int getDungTichXiLanh(){
        return this.dungTichXiLanh;
    }
    public void setDungTichXiLanh(int dungTichXiLanh){
        if (dungTichXiLanh>=50){
            this.dungTichXiLanh=dungTichXiLanh;
        }
        else{
            System.out.println("Khong co dung tich nay");
        }
    }
    @Override
    public double tinhPhiBaoTri(){
        return getGiaTien()*0.02;
    }
    public void hienThiThongTin(){
        super.hienThiThongTin();
        System.out.println("Tinh phi bao tri cua xe la: "+tinhPhiBaoTri());
    }
}

