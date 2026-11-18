package geometri.TriangleClasses;

import geometri.Line;
import geometri.Point;

import java.util.Arrays;

public abstract class Triangle {
    protected Point vertex1;
    protected Point vertex2;
    protected Point vertex3;
    protected Line triangleLine1;
    protected Line triangleLine2;
    protected Line triangleLine3;

    public Triangle() {
        this(new Point(0,0), new Point(1, 1), new Point(2, 0));
    }

    public Triangle(Point vertex1, Point vertex2, Point vertex3) {
        this.vertex1 = vertex1;
        this.vertex2 = vertex2;
        this.vertex3 = vertex3;

        this.triangleLine1 = new Line(vertex1, vertex2);
        this.triangleLine2 = new Line(vertex2, vertex3);
        this.triangleLine3 = new Line(vertex3, vertex1);
    }


    // make it print in a better way so its clear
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
        return Math.sqrt( halfCircumference * (halfCircumference - side1) * (halfCircumference - side2 ) * (halfCircumference - side3 ));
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
    // maybe fix this in the future
    public void moveTriangle(double moveX, double moveY) {
        vertex1.movePoint(moveX, moveY);
        vertex2.movePoint(moveX, moveY);
        vertex3.movePoint(moveX, moveY);
    }

    public Point getVertex1() {
        return vertex1;
    }
    public void setVertex1(Point vertex) {
        this.vertex1 = vertex;
        this.triangleLine1 = new Line(this.vertex1, this.vertex2);
        this.triangleLine1 = new Line(this.vertex1, this.vertex3);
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