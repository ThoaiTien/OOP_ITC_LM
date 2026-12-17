package BaiTapQuanLyPhuongTienGiaoThong;

public class Oto extends PhuongTien {
    private int soChoNgoi;
    public Oto(String maPhuongTien, String tenPhuongTien, double giaTien, int soChoNgoi){
        super(maPhuongTien, tenPhuongTien, giaTien);
        setSoChoNgoi(soChoNgoi);
    }
    public int getSoChoNgoi(){
        return this.soChoNgoi;
    }
    public void setSoChoNgoi(int soChoNgoi){
        if (soChoNgoi>0){
            this.soChoNgoi=soChoNgoi;
        }
        else{
            System.out.println("Khong co so cho nay");
        }
    }
    @Override
    public double tinhPhiBaoTri(){
        return getGiaTien()*0.05;
    }

}
