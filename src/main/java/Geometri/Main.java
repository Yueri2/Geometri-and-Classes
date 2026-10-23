package Geometri;

public class Main {
    public static void main(String[] args) {
        Point myPoint = new Point (3, 4);
        Point nextPoint = new Point (3, 4);
        Line aLine = new Line (myPoint, nextPoint);
        Line algotLine = new Line (myPoint, nextPoint);
        System.out.println(Line.isParallel(aLine, algotLine));
        System.out.println(myPoint);
        myPoint.movePoint(1.3, 3.1);
        System.out.println(myPoint);
        System.out.println(myPoint.getDistanceFromOrigo());
        System.out.println(aLine.getLength());
        aLine.extendLineByScalar(2);
        System.out.println(aLine);
        System.out.println(aLine.getLength());


    }
}