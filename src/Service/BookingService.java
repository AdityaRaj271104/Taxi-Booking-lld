package Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;

import model.Booking;
import model.BookingStatus;
import model.Cab;
import model.Location;
import model.Rider;
import model.VehicleFairEstimate;
import model.VehicleType;
import pricing.PricingStrategy;

public class BookingService {
    private final CabService cabService;
   
    private final PricingStrategy pricingStrategy;

    private final DriverService driverService;

    public BookingService(CabService cabService, PricingStrategy pricingStrategy, DriverService driverService){
        this.cabService = cabService;
        this.pricingStrategy = pricingStrategy;
        this.driverService = driverService;
    }

    public List<VehicleFairEstimate> showAvailableVehicleTypes(Location from, Location to){
        List<VehicleFairEstimate> estimates = new ArrayList<>();
        for(VehicleType type: VehicleType.values()){
            double fare = pricingStrategy.calculateFare(from, to, type);
            double roundedFare = BigDecimal.valueOf(fare).setScale(2, RoundingMode.HALF_UP).doubleValue();
            estimates.add(new VehicleFairEstimate(type, roundedFare));
        }
        return estimates;
    }

    public void requestCab(Rider rider, VehicleType vehicleType, Location dropLocation){

        double fare = pricingStrategy.calculateFare(rider.getCurrentLocation(), dropLocation, vehicleType);

        List<Cab> nearestAvailableCabs = cabService.findNearestAvailableCab(rider.getCurrentLocation(), vehicleType);

        //wait till driver accepts
            for(Cab cab: nearestAvailableCabs){
                //Trigger Notifications
               driverService.triggerRideAcceptance(cab.getDriverName(),fare, dropLocation);
            }
    }

    public Booking bookCab(Cab acceptedCab, Rider rider, Double fare, Location dropLocation){
            acceptedCab.assignToRide();
            Booking booking = new Booking(rider, acceptedCab, rider.getCurrentLocation(), dropLocation, fare);
            booking.setBookingStatus(BookingStatus.CREATED);
            return booking;
    }

    public void driverStartRide(Booking booking, String enteredOtp){

        if(!booking.getOtp().equals(enteredOtp)){
            System.out.println("Invalid otp, ride cannot start");
            return;
        }
        booking.setBookingStatus(BookingStatus.STARTED);
        booking.setRideStartTime(LocalDateTime.now());
        System.out.println("Otp verified, Ride Started");
    }

     public void driverEndRide(Booking booking){
        if(booking.geBookingStatus()!= BookingStatus.STARTED){
            System.out.println("Cannot end ride, ride hasn't started");
            return;
        }
        booking.setBookingStatus(BookingStatus.ENDED);
        booking.setRideEndTime(LocalDateTime.now());

        double finalFare = pricingStrategy.calculateFare(booking.getPickupLocation(), booking.getDropLocation(), booking.getCab().getVehicleType());
        booking.setFare(finalFare);
        System.out.println("Ride ended");
    }




}
