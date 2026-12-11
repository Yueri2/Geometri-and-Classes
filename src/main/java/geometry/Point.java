package geometry;

public class Point {
    private double x;
    private double y;

    public Point(double x, double y){
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ")";
    }

    public void moveHorizontal(double distance){
        this.x += distance;
    }
    public void moveVertical(double distance){
        this.y += distance;
    }

    public void movePoint(double moveX, double moveY){
        moveHorizontal(moveX);
        moveVertical(moveY);
    }

    public double getDistanceFromOrigo(){
         return Math.sqrt(Math.pow(this.x, 2) + Math.pow(this.y, 2));
    }

    public double getX() {
        return x;
    }

    public void setX(double newX) {
        this.x = newX;
    }

    public double getY() {
        return y;
    }

    public void setY(double newY) {
        this.y = newY;
    }
}

