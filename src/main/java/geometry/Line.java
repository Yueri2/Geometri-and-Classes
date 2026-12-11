package geometry;

public class Line {
    private Point startPoint;
    private Point endPoint;

    public Line(Point startpoint, Point endPoint) {
        this.startPoint = startpoint;
        this.endPoint = endPoint;
    }

    @Override
    public String toString() {
        return (this.startPoint.toString()) + ", " + (this.endPoint.toString());
    }

    public double getLineLength() {
        return Math.sqrt(Math.pow(endPoint.getX() - startPoint.getX(), 2) + Math.pow(endPoint.getY() - startPoint.getY(), 2));
    }

    public void extendLineByScalar(double constant) {

        endPoint.setX(startPoint.getX() + (getDeltaX() * constant));
        endPoint.setY(startPoint.getY() + (getDeltaY() * constant));
    }

    public static boolean isParallel(Line line1, Line line2) {
        return line1.getKValue() == line2.getKValue();
    }

    public Point getStartpoint() {
        return startPoint;
    }

    public Point getEndPoint() {
        return endPoint;
    }

    public double getDeltaX() {
        return endPoint.getX() - startPoint.getX();
    }

    public double getDeltaY() {
        return endPoint.getY() - startPoint.getY();
    }
    public double getKValue() {
        return getDeltaY() / getDeltaX();
    }

    /* public Point getCoordinates() {
        return
    } */
}

