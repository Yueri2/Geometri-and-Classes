package geometri;

public class EquilateralTriangle extends Triangle implements Geometri {
    public EquilateralTriangle(Point leftVertex, double sideLength) {
        super(
                leftVertex, // p1

                new Point(leftVertex.getX() +sideLength, leftVertex.getY()), // p2

                new Point(leftVertex.getX() + (sideLength / 2.0), leftVertex.getY() + (sideLength + Math.sqrt(3) / 2.0))); // p3
    }
}