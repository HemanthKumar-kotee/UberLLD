package model;

import java.time.LocalDateTime;

public class Booking {

    private final Rider rider ;

    private final Cab cab ;

    private final Location pickUpLocation ;

    private final Location dropLocation;

    private double fare ;

    private BookingStatus bookingStatus ;

    private final LocalDateTime bookingTime ;

    private LocalDateTime rideStartTime ;

    private LocalDateTime rideEndTime ;

    public Booking(Rider rider, Cab cab , LocalDateTime bookingTime , Location pickUpLocation , Location dropLocation , double fare) {

        this.rider = rider ;
        this.cab = cab ;
        this.bookingTime = bookingTime ;
        this.pickUpLocation = pickUpLocation ;
        this.dropLocation = dropLocation ;
        this.fare = fare ;
    }

    public Rider getRider() {

        return this.rider ;
    }
    public Cab getCab() {

        return this.cab ;
    }

    public LocalDateTime getBookingTime() {

        return this.bookingTime ;
    }
    public Location getPickUpLocation() {

        return this.pickUpLocation ;
    }

    public Location getDropLocation() {

        return this.dropLocation;
    }

    public double getFare() {
        return this.fare ;
    }

    public void setFare(double fare) {

        this.fare = fare ;
    }

    private BookingStatus getBookingStatus() {

        return this.bookingStatus ;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {

        this.bookingStatus = bookingStatus ;
    }

    public LocalDateTime getRideStartTime() {

        return rideStartTime ;
    }

    public void setRideStartTime(LocalDateTime rideStartTime) {

        this.rideStartTime = rideStartTime ;
    }

    public LocalDateTime getRideEndTime() {

        return rideEndTime;
    }

    public void setRideEndTime(LocalDateTime rideEndTime) {

        this.rideEndTime = rideEndTime;
    }

    public String Summary() {

        return "Rider Name " + rider.getName() + " Driver Name " + cab.getName() + " PickUp " + pickUpLocation + " Drop " + dropLocation + " Fare " + fare ;
    }
}
