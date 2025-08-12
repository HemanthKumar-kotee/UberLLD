package pricing;

import model.Location ;
import model.VehicleType ;
public interface PricingStrategy {

    double calculatePrice(Location from , Location to, VehicleType vehicleType) ;
}
