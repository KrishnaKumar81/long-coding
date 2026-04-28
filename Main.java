import java.util.*;

class Customer {
    int customerId;
    String name;
    String phone;
    String rating;

    ArrayList<Trip> trips = new ArrayList<>();

    Customer(int customerId, String name, String phone, String rating) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.rating = rating;
    }

    boolean requestRide(String pickup, String drop, Driver driver) {
        Trip t = new Trip(trips.size() + 1, driver, this, pickup, drop, "Requested", 0, 0, 0);
        trips.add(t);
        return true;
    }

    boolean cancelRide(Trip trip) {
        return trips.remove(trip);
    }

    boolean completeTrip(Trip trip, int startTime, int endTime) {
        trip.startTime = startTime;
        trip.endTime = endTime;
        trip.status = "Completed";
        return true;
    }
}

class Driver {
    String driverId;
    String name;
    String phone;
    String vehicleDetails;
    String location;
    String rating;
    boolean isOnline = false;

    Driver(String driverId, String name, String phone, String vehicleDetails, String location, String rating) {
        this.driverId = driverId;
        this.name = name;
        this.phone = phone;
        this.vehicleDetails = vehicleDetails;
        this.location = location;
        this.rating = rating;
    }

    boolean goOnline(String location) {
        this.location = location;
        isOnline = true;
        return true;
    }

    boolean goOffline() {
        isOnline = false;
        return true;
    }

    boolean acceptRide(Trip trip) {
        trip.status = "Accepted";
        return true;
    }

    boolean completeTrip(Trip trip, int startTime, int endTime) {
        trip.startTime = startTime;
        trip.endTime = endTime;
        trip.status = "Completed";
        return true;
    }
}

class Trip {
    int tripId;
    Driver driver;
    Customer customer;
    String pickup;
    String drop;
    String status;
    int fare;
    int startTime;
    int endTime;

    Trip(int tripId, Driver driver, Customer customer,
         String pickup, String drop, String status,
         int fare, int startTime, int endTime) {

        this.tripId = tripId;
        this.driver = driver;
        this.customer = customer;
        this.pickup = pickup;
        this.drop = drop;
        this.status = status;
        this.fare = fare;
        this.startTime = startTime;
        this.endTime = endTime;
    }
}

class FareEngine {
    int baseFare = 30;
    int perKmRate = 10;

    int estimate(int distanceKm, String rideType) {
        int fare = baseFare + (distanceKm * perKmRate);

        if (rideType.equalsIgnoreCase("premium")) {
            fare *= 2;
        }

        return fare;
    }
}

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Enter Customer ID:");
        int cid = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Customer Name:");
        String cname = sc.nextLine();

        System.out.println("Enter Customer Phone:");
        String cphone = sc.nextLine();

        System.out.println("Enter Customer Rating:");
        String crating = sc.nextLine();

        Customer customer = new Customer(cid, cname, cphone, crating);

        System.out.println("Enter Driver ID:");
        String did = sc.nextLine();

        System.out.println("Enter Driver Name:");
        String dname = sc.nextLine();

        System.out.println("Enter Driver Phone:");
        String dphone = sc.nextLine();

        System.out.println("Enter Vehicle Details:");
        String vehicle = sc.nextLine();

        System.out.println("Enter Driver Location:");
        String dlocation = sc.nextLine();

        System.out.println("Enter Driver Rating:");
        String drating = sc.nextLine();

        Driver driver = new Driver(did, dname, dphone, vehicle, dlocation, drating);

        driver.goOnline(dlocation);
        System.out.println("Enter Pickup Location:");
        String pickup = sc.nextLine();

        System.out.println("Enter Drop Location:");
        String drop = sc.nextLine();

        boolean requested = customer.requestRide(pickup, drop, driver);

        if (requested) {
            Trip trip = customer.trips.get(0);

            driver.acceptRide(trip);

            System.out.println("Enter distance (km):");
            int distance = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter ride type (economy/premium):");
            String rideType = sc.nextLine();

            FareEngine fareEngine = new FareEngine();
            int fare = fareEngine.estimate(distance, rideType);

            trip.fare = fare;

            System.out.println("Estimated Fare: " + fare);

            System.out.println("Enter start time:");
            int start = sc.nextInt();

            System.out.println("Enter end time:");
            int end = sc.nextInt();

            customer.completeTrip(trip, start, end);

            System.out.println("Trip Completed Successfully!");
        } else {
            System.out.println("Ride request failed.");
        }
    }
}