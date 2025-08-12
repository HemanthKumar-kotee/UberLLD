package service;

import model.* ;
import pricing.PricingStrategy ;

import java.time.LocalDateTime;
import java.util.*;

public class BookingService {

    private final CabService cabService;



    private final PricingStrategy pricingStrategy ;

    public BookingService(CabService cabService , PricingStrategy pricingStrategy) {

        this.cabService = cabService ;
        this.pricingStrategy = pricingStrategy ;
    }

    public List<VehicleFareEstimate> showVehicleType(Location from , Location to) {

        List<VehicleFareEstimate> vehicleFareEstimates = new ArrayList<VehicleFareEstimate>();

        for (VehicleType vehicleType : VehicleType.values()) {

            double estimatePrice = pricingStrategy.calculatePrice(from , to , vehicleType) ;
            vehicleFareEstimates.add(new VehicleFareEstimate(vehicleType, estimatePrice));
        }

        return vehicleFareEstimates;
    }

    public Booking bookCab(Rider rider , VehicleType vehicleType , Location dropLocation) {

        Location pickUpLocation = rider.getCurrentLocation() ;

        Cab cab = cabService.findNearestAvailableCab(pickUpLocation, vehicleType) ;

        if (cab == null) {

            throw new RuntimeException("cab not found") ;
        }
        cab.assignToRide() ;
        LocalDateTime pickUpTime = LocalDateTime.now() ;

        double fare = pricingStrategy.calculatePrice(pickUpLocation, dropLocation, cab.getVehicleType()) ;
        Booking booking = new Booking(rider, cab , pickUpTime, pickUpLocation , dropLocation , fare) ;
        booking.setBookingStatus(BookingStatus.CREATED) ;
        return booking ;
    }

    public void startRide(Booking booking) {

        booking.setBookingStatus(BookingStatus.STARTED) ;
        booking.setRideStartTime(LocalDateTime.now()) ;
        System.out.println("Ride Started") ;
    }

    public void endRide(Booking booking) {

        booking.setBookingStatus(BookingStatus.ENDED) ;
        booking.setRideEndTime(LocalDateTime.now()) ;

        double finalFare = pricingStrategy.calculatePrice(booking.getPickUpLocation() , booking.getDropLocation() , booking.getCab().getVehicleType()) ;
        booking.setFare(finalFare) ;
        System.out.println("Ride Ended") ;
    }
}
