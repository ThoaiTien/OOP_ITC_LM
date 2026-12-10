package Baitap;

import java.util.Scanner;

public class Student {
    private String ten;
    private int diemToan, diemHoa;

    public Student(String ten, int diemToan, int diemHoa){
        this.ten=ten;
        this.diemToan=diemToan;
        this.diemHoa=diemHoa;
    }
    double diemTrungBinh(){
        return ((double)this.diemToan+this.diemHoa)/2;
    }
    void hienThi(){
        System.out.println("Ten la: " +ten +" " +diemToan +" " +diemHoa + " " +diemTrungBinh());
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        Student st1 = new Student(sc.nextLine(), sc.nextInt(), sc.nextInt());
        st1.hienThi();
    }
}
