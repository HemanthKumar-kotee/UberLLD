package model;

public class Location {

    private final double x ;

    private final double y ;
    public Location(double x , double y) {

        this.x = x ;
        this.y = y ;
    }

    public double getX() {

        return this.x ;
    }
    public double getY() {

        return this.y ;
    }

    public double distanceTo(Location other) {

        double xDiff = this.x - other.getX();
        double yDiff = this.y - other.getY();
        return Math.sqrt(xDiff * xDiff + yDiff * yDiff) ;
    }
}
