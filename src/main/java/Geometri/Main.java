package Geometri;

public class Main {
    public static void main(String[] args) {
        Point myPoint = new Point (1.2, 1.3);
        System.out.println(myPoint);
        myPoint.movePoint(1.3, 3.1);
        System.out.println(myPoint);
        System.out.println(myPoint.getDistance());
    }
}