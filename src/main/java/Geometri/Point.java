package Geometri;

public class Point {
    private double x;
    private double y;

    public Point(double x, double y){
        this.x = x;
        this.y = y;
    }

    public void movePoint(double moveX, double moveY){
        this.x += moveX;
        this.y += moveY;

    }
    @Override
    public String toString() {
        return String.valueOf(this.x) + ", " + String.valueOf(this.y);
    }

    public double getDistance(){
         return Math.sqrt(Math.pow(this.x, 2) + Math.pow(this.y, 2));
    }
    public getCoordinates(){

    }
}

