package geometri;

import geometri.TriangleClasses.EquilateralTriangle;
import geometri.TriangleClasses.Triangle;

public class Main {
    public static void main(String[] args) {
        Triangle eqiTriangle = new EquilateralTriangle(new Point(1, 2), 2);
        System.out.println(eqiTriangle.toString());

    }
}