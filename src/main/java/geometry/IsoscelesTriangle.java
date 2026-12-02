package geometry;

public class IsoscelesTriangle extends Triangle {

    public IsoscelesTriangle(Point leftVertex, double base, double height) {
        super(leftVertex,
                new Point(leftVertex.getX() + base, leftVertex.getY()+ height),

                new Point(leftVertex.getX() + base, leftVertex.getY())
        );
    }
}
