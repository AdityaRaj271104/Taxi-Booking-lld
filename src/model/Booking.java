package model;

import java.time.LocalDateTime;

public class Booking {
    private final Rider rider;
    private final Cab cab;
    private final Location pickupLocation;
    private final Location dropLocation;
    private final LocalDateTime bookingTime;
    private LocalDateTime rideStarTime;
    private LocalDateTime rideEndTime;

    private double fare;
    private BookingStatus status;

    private String otp;

    public Booking(Rider rider, Cab cab, Location pickupLocation, Location dropLocation, double fare){
        this.rider = rider;
        this.cab = cab;
        this.pickupLocation = pickupLocation;
        this.dropLocation = dropLocation;
        this.bookingTime = LocalDateTime.now();
        this.fare = fare;
        this.otp = generateOtp();
    }

    public Rider getRider(){
        return rider;
    }
    public Cab getCab(){
        return cab;
    }
    public Location getPickupLocation(){
        return pickupLocation;
    }

    public Location getDropLocation(){
        return dropLocation;
    }

    public LocalDateTime getBookingTime(){
        return bookingTime;
    }

    public double getFare(){
        return fare;
    }
    public void setFare(double fare){
        this.fare = fare;
    }
    public BookingStatus geBookingStatus(){
        return status;
    }

    public void setBookingStatus(BookingStatus status){
        this.status = status;
    }

    public LocalDateTime getRideStartTime(){
        return rideStarTime;
    }

    public void setRideStartTime(LocalDateTime rideStartTime){
        this.rideStarTime = rideStartTime;
    }

    public LocalDateTime getRideEndTime(){
        return rideEndTime;
    }


    public void setRideEndTime(LocalDateTime rideEndTime){
        this.rideEndTime = rideEndTime;
    }

    public String generateOtp(){
            int otp = 1000 + (int)(Math.random()*9000);
            return String.valueOf(otp);
    }

    public String getOtp(){
        return otp;
    }

    public void Summary(){
        System.out.println("Booking Summary");
        System.out.println("rider: "+ rider.getName());
        System.out.println("driver: "+ cab.getDriverName());
        System.out.println("PickeUp: "+ pickupLocation+ "-> Drop "+ dropLocation);
        System.out.println("vehicle: "+ cab.getVehicleType());
        System.out.println("Fare: "+ fare);
        System.out.println("Time: "+ bookingTime);
    }

    
}
