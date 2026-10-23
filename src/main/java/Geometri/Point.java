package Geometri;

public class Point {
    private double x;
    private double y;

    public Point(double x, double y){
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return String.valueOf(this.x) + ", " + String.valueOf(this.y);
    }

    public void movePoint(double moveX, double moveY){
        this.x += moveX;
        this.y += moveY;

    }

    public double getDistanceFromOrigo(){
         return Math.sqrt(Math.pow(this.x, 2) + Math.pow(this.y, 2));
    }
    public  void getCoordinates(){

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

