package service;

import java.util.* ;

import model.Cab ;
import model.VehicleType ;
import model.Location ;

public class CabService {

    private final List<Cab> cabs = new ArrayList< >() ;

    public void registerCab(String id , String name , Location location , VehicleType vehicleType) {

        Cab cab = new Cab(id , name , location , vehicleType) ;
        cabs.add(cab) ;

    }

    public Cab findNearestAvailableCab(Location riderLocation , VehicleType vehicleType) {

        Cab  nearestCab = null ;
        double minDistance = Double.MAX_VALUE ;

        for (Cab cab : cabs) {

            Location location = cab.getLocation() ;

            if (cab.isAvailable() && cab.getVehicleType() == vehicleType) {
                if (minDistance < location.distanceTo(riderLocation)) {
                    minDistance = location.distanceTo(riderLocation);
                    nearestCab = cab;
                }
            }
        }
        return nearestCab ;
    }
}
