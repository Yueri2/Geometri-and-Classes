package geometri;

import java.util.Arrays;

public class Triangle {
    private Point vertex1;
    private Point vertex2;
    private Point vertex3;
    private Line triangleLine1;
    private Line triangleLine2;
    private Line triangleLine3;

    public Triangle(Point vertex1, Point vertex2, Point vertex3) {
        this.vertex1 = vertex1;
        this.vertex2 = vertex2;
        this.vertex3 = vertex3;

        this.triangleLine1 = new Line(vertex1, vertex2);
        this.triangleLine2 = new Line(vertex2, vertex3);
        this.triangleLine3 = new Line(vertex3, vertex1);
    }

    @Override
    public String toString() {
        return (this.vertex1.toString()) + ", " + (this.vertex2.toString()) + ", " + (this.vertex3.toString());
    }

    public double getTriangleCircumference() {
        return (triangleLine1.getLineLength() + triangleLine2.getLineLength() + triangleLine3.getLineLength());
    }

    public double getTriangleArea() {
        double halfCircumference = getTriangleCircumference()/2;
        double side1 = triangleLine1.getLineLength();
        double side2 = triangleLine2.getLineLength();
        double side3 = triangleLine3.getLineLength();
        double area = Math.sqrt( halfCircumference * (halfCircumference - side1) * (halfCircumference - side2 ) * (halfCircumference - side3 ));
        return area;
    }

    public boolean checkUniformTriangle(Triangle refrenceTriangle) {
        // Side to Side to Side method, to check if they are uniform
        double[] originalTriangleSides = {triangleLine1.getLineLength(), triangleLine2.getLineLength(), triangleLine3.getLineLength()};
        double[] refrenceTriangleSides = {refrenceTriangle.triangleLine1.getLineLength(), refrenceTriangle.triangleLine2.getLineLength(),
                refrenceTriangle.triangleLine3.getLineLength()};

        Arrays.sort(originalTriangleSides);
        Arrays.sort(refrenceTriangleSides);

        double firstFactor = refrenceTriangleSides[0] / originalTriangleSides[0];
        double secondFactor = refrenceTriangleSides[1] / originalTriangleSides[1];
        double thirdFactor = refrenceTriangleSides[2] / originalTriangleSides[2];

        return firstFactor == secondFactor && secondFactor == thirdFactor;
    }

    public boolean checkCongurentriangle(Triangle refrenceTriangle) {
        // Side to Side to Side method, to check if they are uniform
        double[] originalTriangleSides = {triangleLine1.getLineLength(), triangleLine2.getLineLength(), triangleLine3.getLineLength()};
        double[] refrenceTriangleSides = {refrenceTriangle.triangleLine1.getLineLength(), refrenceTriangle.triangleLine2.getLineLength(),
                refrenceTriangle.triangleLine3.getLineLength()};

        Arrays.sort(originalTriangleSides);
        Arrays.sort(refrenceTriangleSides);

        boolean firstFactor = refrenceTriangleSides[0] == originalTriangleSides[0];
        boolean secondFactor = refrenceTriangleSides[1] == originalTriangleSides[1];
        boolean thirdFactor = refrenceTriangleSides[2] == originalTriangleSides[2];

        return firstFactor && secondFactor && thirdFactor;
    }

    public Triangle moveTriangle(double moveX, double moveY) {
        vertex1.movePoint(moveX, moveY);
        vertex2.movePoint(moveX, moveY);
        vertex3.movePoint(moveX, moveY);
        return new Triangle(vertex1, vertex2, vertex3);
    }

    public Point getVertex1() {
        return vertex1;
    }
    public void setVertex1(Point vertex) {
        this.vertex1 = vertex;
    }

    public Point getVertex2() {
        return vertex2;
    }
    public void setVertex2(Point vertex) {
        this.vertex2 = vertex;
    }

    public Point getVertex3() {
        return vertex3;
    }
    public void setVertex3(Point vertex) {
        this.vertex3 = vertex;
    }
}
