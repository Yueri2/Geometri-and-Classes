package geometri;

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
        // The slope of the first line is  𝑚1= 𝑦2−𝑦1 / 𝑥2−𝑥1
        // and the slope of the second is  𝑚2= 𝑦4−𝑦3 / 𝑥4−𝑥3
        // The lines are parallel if and only if  𝑚1=𝑚2
        // or try to see if both k's are equal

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

