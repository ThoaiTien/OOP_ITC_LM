package Baitap;

import java.util.Scanner;

public class Account {
    private String ID, customerID;
    private String username, password;

    public Account(String ID, String customerID, String username, String password){
        this.ID=ID;
        this.customerID=customerID;
        this.username=username;
        this.password=password;
    }
    boolean checkLogin(String username, String password){
        if (this.username.endsWith(username)&&this.password.endsWith(password)){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        sc.nextLine();
        Account [] accountlist = new Account[n];
        for (int i = 0; i<n; i++){
            accountlist[i]=new Account(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
        }
        int q = sc.nextInt(); sc.nextLine();
        for (int i = 0; i<q; i++){
            String username = sc.nextLine();
            String password = sc.nextLine();
            boolean check = false;
            for (int j = 0; j<n ; j++){
                if (accountlist[j].checkLogin(username, password)){
                    check = true;
                    break;
                }
            }
            if (check){
                System.out.println("Login thanh cong");
            }
            else{
                System.out.println("Login that bai");
            }
        }
    }
}
