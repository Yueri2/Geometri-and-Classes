package geometry;

public class IsoscelesTriangle extends Triangle {
    private double base;
    private double height;

    public IsoscelesTriangle(Point leftVertex, double base, double height) {
        super(leftVertex,
                new Point(leftVertex.getX() + (base / 2.0), leftVertex.getY()+ height),

                new Point(leftVertex.getX() + base, leftVertex.getY())
        );
    }

    @Override
    public String toString() {
        double baseAngle = Math.toDegrees(Math.atan(height / (base / 2.0)));
        return super.toString() + " with base angle" + Math.round(baseAngle) + " degrees";
    }

    @Override
    public String getSubclassType() {
        return "IsoscelesTriangle";
    }
}
