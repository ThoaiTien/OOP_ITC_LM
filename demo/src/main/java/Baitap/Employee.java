package Baitap;

import java.util.Scanner;

public class Employee {
    private String hoTen;
    private String CCCD;
    
    public Employee(){

    }
    public Employee(String hoTen, String CCCD){
        this.hoTen=hoTen;
        this.CCCD=CCCD;
    }
    void nhapHoTen(){
        Scanner sc = new Scanner(System.in);
        hoTen=sc.nextLine();
        CCCD=sc.nextLine();
    }
    void xuatHoTen(){
        System.out.println("Ho ten: " +hoTen + " " +"Can cuoc cong dan" +" " +CCCD);
    }
    public static void main(String[] args) {
        Employee cd1 = new Employee();
        cd1.nhapHoTen();
        cd1.xuatHoTen();
    }
}
