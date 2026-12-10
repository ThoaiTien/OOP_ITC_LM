package Baitap;

public class SanPhamNangCao {
    private String maSP;
    private String tenSP;
    private double donGiaSP;
    private int sLuongSP;

    public SanPhamNangCao(String maSP, String tenSP, double donGiaSP, int sLuongSP){
        this.maSP=maSP;
        this.tenSP=tenSP;
        this.donGiaSP=donGiaSP;
        this.sLuongSP=sLuongSP;
    }
    public String GetMaSP(){
        return this.maSP;
    }
    public String TenSP(){
        return this.tenSP;
    }
    public double donGiaSP(){
        return this.donGiaSP();
    }

}
