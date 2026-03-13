import java.sql.Time;
import java.util.Date;
import java.util.Calendar;

public class Main {
    public static void main(String[] args) {

        // Create addresses
        Address uzbekistanAddress = new Address("Tashkent International Airport, 13","Tashkent","Tashkent Region","100167","Uzbekistan");
        Address laAddress = new Address("1 World Way", "Los Angeles", "California", "90045", "USA");
        Address russiaAddress = new Address("Sheremetyevo Airport, Khimki","Moscow","Moscow Oblast", "141400", "Russia");
        // Create airports
        Airport tashkent = new Airport("Tashkent International Airport", uzbekistanAddress, "TAS");
        Airport moscow = new Airport("Sheremetyevo International Airport", russiaAddress, "SVO");
        Airport newYork = new Airport("John F. Kennedy International Airport", laAddress, "JFK");

        System.out.println("Airports created:");
        System.out.println("- " + tashkent.getName() + " (" + tashkent.getCode() + ")");
        System.out.println("- " + moscow.getName() + " (" + moscow.getCode() + ")");
        System.out.println("- " + newYork.getName() + " (" + newYork.getCode() + ")\n");

        // Create an aircraft
        Aircraft boeing777 = new Aircraft("Boeing 777", "B777", 2018);

        // Add seats to the aircraft
        for (int i = 1; i <= 10; i++) {
            SeatClass seatClass = (i <= 2) ? SeatClass.FIRST_CLASS :
                    (i <= 5) ? SeatClass.BUSINESS : SeatClass.ECONOMY;
            SeatType seatType = (i % 3 == 0) ? SeatType.EXTRA_LEG_ROOM : SeatType.REGULAR;
            boeing777.addSeat(new Seat("A" + i, seatType, seatClass));
            boeing777.addSeat(new Seat("B" + i, seatType, seatClass));
            boeing777.addSeat(new Seat("C" + i, seatType, seatClass));
        }
        System.out.println("Aircraft created: " + boeing777.getName() +
                " with " + boeing777.getSeats().size() + " seats\n");

        // Create a flight
        Flight flight101 = new Flight("BA101", tashkent, moscow, 360);
        System.out.println("Flight created: " + flight101.getFlightNumber() +
                " from " + flight101.getDeparture().getCode() +
                " to " + flight101.getArrival().getCode() + "\n");

        // Create schedules
        WeeklySchedule mondaySchedule = new WeeklySchedule(1, Time.valueOf("10:00:00"));
        WeeklySchedule wednesdaySchedule = new WeeklySchedule(3, Time.valueOf("10:00:00"));
        WeeklySchedule fridaySchedule = new WeeklySchedule(5, Time.valueOf("10:00:00"));

        flight101.addWeeklySchedule(mondaySchedule);
        flight101.addWeeklySchedule(wednesdaySchedule);
        flight101.addWeeklySchedule(fridaySchedule);

        System.out.println("Weekly schedules added to flight " + flight101.getFlightNumber());

        // Create a flight instance
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 10);
        cal.set(Calendar.MINUTE, 0);
        Date todayFlight = cal.getTime();

        FlightInstance instance101 = new FlightInstance(todayFlight, "A12", boeing777, flight101);
        System.out.println("Flight instance created for " + todayFlight +
                " at gate " + instance101.getGate() + "\n");

        // Create a customer
        Account customerAccount = new Account("2501041", "password123");
        Address customerAddress = new Address("Zuhro", "Margilan", "Tashkent", "10001", "UZB");
        Customer saidanasxon = new Customer("Saidanasxon Saydullyev", customerAddress, "saidanasxon@email.com",
                "555-1234", customerAccount, "FF123456");
        System.out.println("Customer created: " + saidanasxon.getName() +
                " (Frequent Flyer: " + saidanasxon.getFrequentFlyerNumber() + ")\n");

        // Create passengers
        Passenger saidanasxonPassenger = new Passenger("Saidanasxon Saydullyev", "AB123456", new Date(07, 02, 10));
        Passenger suhrobjonPassenger = new Passenger("Qobulov Suhrobjon", "CD789012", new Date(07, 02, 22));

        // Create Reservation
        FlightReservation reservation1 = new FlightReservation("R001", instance101);

        // Create flight seats
        FlightSeat seat1 = new FlightSeat("A1", SeatType.REGULAR, SeatClass.FIRST_CLASS, 899.99);
        FlightSeat seat2 = new FlightSeat("A2", SeatType.REGULAR, SeatClass.FIRST_CLASS, 899.99);

        // Add passengers to reservation
        reservation1.addPassenger(saidanasxonPassenger, seat1);
        reservation1.addPassenger(suhrobjonPassenger, seat2);
        reservation1.confirm();

        System.out.println("Reservation created: " + reservation1.getReservationNumber());
        System.out.println("Passengers: " + reservation1.getPassengers().size());
        System.out.println("Total fare: $" + reservation1.getTotalFare() + "\n");

        // Create an itinerary
        Itinerary itinerary = new Itinerary(saidanasxon.getAccount().getId(), tashkent, moscow);
        itinerary.addReservation(reservation1);

        Flight flight102 = new Flight("BA102", tashkent, moscow, 330);
        FlightInstance returnInstance = new FlightInstance(
                new Date(todayFlight.getTime() + 7*24*60*60*1000), "B7", boeing777, flight102);

        FlightReservation reservation2 = new FlightReservation("R002", returnInstance);
        FlightSeat returnSeat1 = new FlightSeat("B1", SeatType.REGULAR, SeatClass.FIRST_CLASS, 899.99);
        FlightSeat returnSeat2 = new FlightSeat("B2", SeatType.REGULAR, SeatClass.FIRST_CLASS, 899.99);
        reservation2.addPassenger(saidanasxonPassenger, returnSeat1);
        reservation2.addPassenger(suhrobjonPassenger, returnSeat2);
        reservation2.confirm();

        itinerary.addReservation(reservation2);
        System.out.println("Itinerary created with " + itinerary.getReservations().size() +
                " flights from " + itinerary.getStartingAirport().getCode() +
                " to " + itinerary.getFinalAirport().getCode());


        // Payment

        boolean paymentSuccess = itinerary.makePayment();
        System.out.println("Payment completed: " + paymentSuccess + "\n");

        // Demonstrate polymorphism
        System.out.println("Polymorphism Demonstration: ");
        Person person1 = saidanasxon;
        Person person2 = new Admin("Admin User", customerAddress, "admin@airline.com",
                "555-0000", new Account("admin", "admin123"));

        System.out.println("Person 1 (Customer): " + person1.getName() + " - " + person1.getClass().getSimpleName());
        System.out.println("Person 2 (Admin): " + person2.getName() + " - " + person2.getClass().getSimpleName());

        // Demonstrate flight status update
        System.out.println("\nFlight Status Update: ");
        instance101.updateStatus(FlightStatus.DELAYED);

        // Cancel a reservation
        System.out.println("\nCancellation: ");
        System.out.println("Reservation " + reservation2.getReservationNumber() +
                " status: " + reservation2.getStatus());
        reservation2.cancel();
        System.out.println("After cancellation - status: " + reservation2.getStatus());

        // Show itinerary cancellation
        System.out.println("\nItinerary Cancellation:");
        System.out.println("Cancelling entire itinerary...");
        itinerary.cancel();
        System.out.println("All reservations in itinerary cancelled");
    }
}