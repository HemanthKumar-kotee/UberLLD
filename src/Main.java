import model.* ;
import service.* ;
import pricing.* ;

import java.util.* ;
public class Main {

    public static void main(String[] args) {

        RiderService riderService = new RiderService() ;
        CabService cabService = new CabService() ;
        PricingStrategy  strategy = new VehicleTypePricing() ;

        BookingService bookingService = new BookingService(cabService , strategy) ;

        Rider rider = riderService.registerRider("r1" , "UberJava") ;
        Location pickUp = new Location(10 , 10) ;
        rider.setCurrentLocation(pickUp) ;

        Location destination = new Location(20 , 20) ;

        cabService.registerCab("c1" , "driverOne" , new Location(11 , 11) , VehicleType.AUTO) ;
        cabService.registerCab("c2" , "driverTwo" , new Location(14 , 11) , VehicleType.SEDAN) ;
        cabService.registerCab("c3" , "driverThree" , new Location(21 , 11) , VehicleType.BIKE) ;
        cabService.registerCab("c4" , "driverFour" , new Location(15 , 11) , VehicleType.SUV) ;
        cabService.registerCab("c5" , "driverFive" , new Location(10 , 11) , VehicleType.SEDAN) ;

        System.out.println("Fare Estimation") ;
        List<VehicleFareEstimate> estimate = bookingService.showVehicleType(pickUp , destination) ;

        for (VehicleFareEstimate e : estimate) {

            System.out.println("- " + e) ;
        }

        VehicleType selectedVehicleType = VehicleType.SEDAN ;

        Booking booking ;
        try {

            booking = bookingService.bookCab(rider , selectedVehicleType , destination) ;

        } catch (RuntimeException e) {

            System.out.println("Booking Failed " + e.getMessage()) ;
            return ;
        }

        bookingService.startRide(booking) ;
        System.out.println("Ride is in progress") ;

        for (int i = 0 ; i < 5 ; i++) {

            try {
                System.out.println("After Direction Moving toward destination " +  i + " Meters") ;
                Thread.sleep(1000) ;
            }

            catch (InterruptedException e) {

                Thread.currentThread().interrupt() ;
            }
        }
        System.out.println("Reached to Destination. End Ride ") ;

        bookingService.endRide(booking) ;
        System.out.println("Final Summary") ;

        booking.Summary() ;
    }
}
