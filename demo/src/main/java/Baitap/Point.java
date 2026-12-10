package Baitap;

public class Point {
    int x,y;
    public Point(){
        this.x=0;
        this.y=0;
    }
    public void khoigan(int a, int b){
        this.x=a;
        this.y=b;
    }
    public void diChuyen(int dx, int dy){
        this.x+=dx;
        this.y+=dy;
    }
    void hienThi(){
        System.out.println("Toa do:");
        System.out.print("(x,v)=("+ x +"," + y + ")\n");
    }
    public static void main(String[] args) {
        Point p1 = new Point();
        p1.hienThi();
        p1.khoigan(3,5);
        p1.hienThi();
        p1.diChuyen(2, 5);
        p1.hienThi();
        System.out.println("\n");
    }
}
