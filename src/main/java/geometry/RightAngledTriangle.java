package geometry;

public class RightAngledTriangle extends Triangle {

    public RightAngledTriangle(Point rightAngleVertex, double cathetus1, double cathetus2) {
        super(rightAngleVertex,
                new Point(rightAngleVertex.getX() + cathetus1, rightAngleVertex.getY()),

                new Point(rightAngleVertex.getX(), rightAngleVertex.getY() + cathetus2)
        );
    }
    public double[] getAngles() {
        double cathetus1Length = triangleLine1.getLineLength();
        double cathetus2Length = triangleLine3.getLineLength();

        double rightAngle = 90;
        double angleFromCathetus1 = Math.toDegrees(Math.atan(cathetus2Length / cathetus1Length));
        double angleFromCathetus2 = 90.0 - angleFromCathetus1;

        return new double[] {rightAngle, angleFromCathetus1, angleFromCathetus2};

    }

    @Override
    public String getSubclassType() {
        return "RightAngledTriangle";
    }
}
