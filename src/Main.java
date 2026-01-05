import java.util.List;
import java.util.Scanner;
import Service.BookingService;
import Service.CabService;
import Service.DriverService;
import Service.RiderService;
import model.Booking;
import model.BookingStatus;
import model.Location;
import model.Rider;
import model.VehicleFairEstimate;
import model.VehicleType;
import pricing.PricingStrategy;
import pricing.SurgePricingStrategy;

public class Main {
    public static void main(String[] args){
        RiderService riderService = new RiderService();
        CabService cabService = new CabService();
        DriverService driverService = new DriverService();
        PricingStrategy strategy = new SurgePricingStrategy(102730);
        BookingService bookingService = new BookingService(cabService, strategy, driverService);

        // regsiter rider
        Rider rider = riderService.regesterRider("r1", "Lava");
        Location pickup = new Location(10, 10);
        rider.setCurrentLocation(pickup);

        //set destination location
        Location destination = new Location(20,20);

        //register drivers
        driverService.regesterDriver("d1", "driverOne");
        driverService.regesterDriver("d2", "driverTwo");
        driverService.regesterDriver("d3", "driverThree");
        driverService.regesterDriver("d4", "driverFour");
        driverService.regesterDriver("d5", "driverFive");


        cabService.registerCab("c1",driverService.getDriver("d1").getName(), new Location(11, 11), VehicleType.AUTO);
        cabService.registerCab("c2","driverTwo", new Location(14, 11), VehicleType.BIKE);
        cabService.registerCab("c3","driverThree", new Location(21, 11), VehicleType.SUV);
        cabService.registerCab("c4","driverFour", new Location(15, 11), VehicleType.AUTO);
        cabService.registerCab("c5","driverFive", new Location(10, 11), VehicleType.SEDAN);

        System.out.println("Fair estimation");
        List<VehicleFairEstimate> estimates = bookingService.showAvailableVehicleTypes(pickup, destination);

        for(VehicleFairEstimate e: estimates){
            System.out.println(" -" + e);
        }

        VehicleType selectedVehicleType = VehicleType.SEDAN;

        Booking booking;
        try{
            bookingService.requestCab(rider, selectedVehicleType, destination);

            booking = bookingService.bookCab(cabService.getCab(0), rider, 100.0, destination);
            System.out.println("Booking created Otp generated "+ booking.getOtp());
        }
        catch(RuntimeException e){
            System.out.println("Booking failed "+ e.getMessage());
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Pls enter otp to start the ride");
        String enteredOtp = scanner.nextLine();

        bookingService.driverStartRide(booking, enteredOtp);
        if(booking.geBookingStatus() != BookingStatus.STARTED){
            return;
        }

        
        System.out.println("Ride in progress;");

        for(int i = 1; i<=5; i++){
            try{
                 System.out.println("After direction move left"+ i+ "meters");
                Thread.sleep(1000);
            }
            catch(InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Reached to destination, Ending Ride");
        bookingService.driverEndRide(booking);

        System.out.println("Final Summary");
        booking.Summary();;
    }
}
