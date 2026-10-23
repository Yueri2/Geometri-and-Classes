package Geometri;

public class Line {
    private Point startPoint;
    private Point endPoint;
    public Line (Point startpoint, Point endPoint) {
        this.startPoint = startpoint;
        this.endPoint = endPoint;
    }

    @Override
    public String toString() {
        return (this.startPoint.toString()) + ", " + (this.startPoint.toString());
    }

    public double getLength() {
        return Math.sqrt(Math.pow(endPoint.getX() - startPoint.getX(), 2) + Math.pow(endPoint.getY() - startPoint.getY(), 2));
    }
    // make better later
    public void extendLineByScalar(double k) {
        startPoint.setX(startPoint.getX() * k);
        startPoint.setY(startPoint.getY() * k);
        endPoint.setX(startPoint.getX() * k);
        endPoint.setY(startPoint.getY() * k);
    }

    private void standadise(Line line) {

    }

    public static boolean isParallel(Line line1, Line line2) {

        return
    }

    public Point getStartpoint () {
        return startPoint;
    }
    public Point getEndPoint () {
        return endPoint;
    }
}

