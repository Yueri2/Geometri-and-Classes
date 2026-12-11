package geometry;

public class ScaleneTriangle extends Triangle {

    public ScaleneTriangle(Point vertex1, Point vertex2, Point vertex3) {
        super(vertex1, vertex2, vertex3);
        double side1Length = triangleLine1.getLineLength();
        double side2Length = triangleLine2.getLineLength();
        double side3Length = triangleLine3.getLineLength();
    }

    @Override
    public String getSubclassType() {
        return "ScaleneTriangle";
    }
}
