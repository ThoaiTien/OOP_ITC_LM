package BaiTapQuanLyPhuongTienGiaoThong;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<PhuongTien> ds = new ArrayList<>();
        ds.add(new Oto("PT01", "Toyota Vios", 500000000, 4));
        ds.add(new XeMay("PT02", "Honda ViSion", 35000000, 110));
        ds.add(new Oto("PT03", "Mazada", 750000000, 6));
        ds.add(new XeMay("PT04", "Sh mode", 85000000, 125));
        System.out.println("DANH SACH PHUONG TIEN HIEN");
        for (PhuongTien pt: ds){
            pt.hienThiThongTin();
        }
        double tongPhiBaoTri=0;
        for (PhuongTien pt : ds){
            tongPhiBaoTri+=pt.tinhPhiBaoTri();
        }
        double maxPhi=0;
        PhuongTien maxPT=null;
        for (PhuongTien pt: ds){
            if (pt.tinhPhiBaoTri()>maxPhi){
                maxPhi=pt.tinhPhiBaoTri();
                maxPT=pt;
            }
        }
        System.out.println("Phi bao tri cao nhat la: "+maxPhi);
        System.out.println("Tong phi bao tri la:" +tongPhiBaoTri);
    }

}
