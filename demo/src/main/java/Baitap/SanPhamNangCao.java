package Baitap;

public class SanPhamNangCao {
    private String maSP;
    private String tenSP;
    private double donGiaSP;
    private int soLuongSP;

    public SanPhamNangCao(String maSP, String tenSP, double donGiaSP, int soLuongSP){
        this.maSP=maSP;
        this.tenSP=tenSP;
        this.donGiaSP=donGiaSP;
        this.soLuongSP=soLuongSP;
    }
    public String GetMaSP(){
        return this.maSP;
    }
    public String GetTenSP(){
        return this.tenSP;
    }
    public double GetdonGiaSP(){
        return this.donGiaSP;
    }
    public int GetSoLuongSP(){
        return this.soLuongSP;
    }
    public void setdonGiaSP(double donGiaSP){
        if(donGiaSP>0){
            this.donGiaSP=donGiaSP;
        }
        else{
            System.out.println("Loi gia");
        }
    }
    public void soLuongSP(int soLuongSP){
        if (soLuongSP>=0){
            this.soLuongSP=soLuongSP;
        }
        else{
            System.out.println("Sai so luong");
        }
    }
    public double tongGiaTriTonKho(){
        return this.donGiaSP*this.soLuongSP;
    }
    public void banHang(int soLuongThucTe){
        if (soLuongSP>0){
            this.soLuongSP=this.soLuongSP-soLuongThucTe;
            System.out.println("so Luong con lai la:" +this.soLuongSP);
        }
        else{
            System.out.println("Kho da het hang");
        }
        
    }
    public void hienThiSanPham(){
        System.out.println("Ma San Pham la: "+this.maSP);
        System.out.println("Ten San Pham la: "+this.tenSP);
        System.out.println("Don gia San Pham la: "+this.donGiaSP);
        System.out.println("So luong ton kho cua san Pham la: "+this.soLuongSP);
        System.out.printf("Tong gia tri ton kho la: %.2f",tongGiaTriTonKho());
        System.out.println();
    }
    public static void main(String[] args) {
        SanPhamNangCao sp1 = new SanPhamNangCao("123415", "Banh", 8.5, 10);
        sp1.hienThiSanPham();
        sp1.banHang(3);
        sp1.hienThiSanPham();
    }
   
}

