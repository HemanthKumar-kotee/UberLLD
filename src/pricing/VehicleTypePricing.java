package pricing;

import model.VehicleType;
import model.Location;
public class VehicleTypePricing implements PricingStrategy {

    @Override
    public double calculatePrice(Location from, Location to, VehicleType vehicleType) {

        double basePrice ;

        switch (vehicleType) {

            case BIKE -> basePrice = 2.0 ;
            case AUTO -> basePrice = 4.0 ;
            case SEDAN -> basePrice = 6.0 ;
            case SUV -> basePrice = 8.0 ;
            default -> basePrice = 1.0 ;
        }

        double distance = from.distanceTo(to) ;

        return basePrice * distance ;
    }
}
