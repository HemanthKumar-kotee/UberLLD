package model;

public class Cab {

    private final String id ;

    private final String driverName ;

    private Location location ;

    private boolean isAvailable ;

    private final VehicleType vehicleType ;

    public Cab(String id, String driverName , Location location , VehicleType vehicleType) {

        this.id = id ;
        this.driverName = driverName ;
        this.isAvailable = true ;
        this.location = location ;
        this.vehicleType = vehicleType ;
    }

    public String getId() {

        return this.id ;
    }

    public String getName() {

        return this.driverName ;
    }

    public VehicleType getVehicleType() {

        return this.vehicleType ;
    }

    public Location getLocation() {

        return this.location ;
    }

    public boolean isAvailable() {

        return this.isAvailable ;
    }

    public void assignToRide() {

        isAvailable = false ;
    }
    public void setLocation(Location location) {

        this.location = location ;
    }
}
