package geometri;

public class Triangle {
    private Point vertex1;
    private Point vertex2;
    private Point vertex3;

    public Triangle(Point vertex1, Point vertex2, Point vertex3) {
        this.vertex1 = vertex1;
        this.vertex2 = vertex2;
        this.vertex3 = vertex3;
    }

    @Override
    public String toString() {
        return (this.vertex1.toString()) + ", " + (this.vertex2.toString()) + ", " + (this.vertex2.toString());
    }

    public double calculateTriangleCircumference() {
        Line triangleLine1 = new Line(vertex1, vertex2);
        Line triangleLine2 = new Line(vertex2, vertex3);
        Line triangleLine3 = new Line(vertex3, vertex1);

        return (triangleLine1.getLineLength() + triangleLine2.getLineLength() + triangleLine3.getLineLength());
    }
    
    public Point getVertex1() {
        return vertex1;
    }

}
