import java.util.Date;
import java.util.List;
import java.util.ArrayList;

public class Itinerary {
    private String customerId;
    private Airport startingAirport;
    private Airport finalAirport;
    private Date creationDate;
    private List<FlightReservation> reservations;
    private boolean paymentCompleted;

    public Itinerary(String customerId, Airport startingAirport, Airport finalAirport) {
        this.customerId = customerId;
        this.startingAirport = startingAirport;
        this.finalAirport = finalAirport;
        this.creationDate = new Date();
        this.reservations = new ArrayList<>();
        this.paymentCompleted = false;
    }

    public List<FlightReservation> getReservations() {
        return reservations;
    }

    public boolean addReservation(FlightReservation reservation) {
        return reservations.add(reservation);
    }

    public boolean makeReservation() {
        // Logic to book all flights in the itinerary
        for (FlightReservation reservation : reservations) {
            reservation.confirm();
        }
        return true;
    }

    public boolean makePayment() {
        if (reservations.isEmpty()) {
            return false;
        }

        double totalAmount = 0.0;
        for (FlightReservation reservation : reservations) {
            totalAmount += reservation.getTotalFare();
        }

        // Process payment (simplified)
        System.out.println("Processing payment of $" + totalAmount + " for itinerary");
        this.paymentCompleted = true;
        return true;
    }

    public boolean cancel() {
        for (FlightReservation reservation : reservations) {
            reservation.cancel();
        }
        return true;
    }

    // Getters and Setters
    public String getCustomerId() { return customerId; }

    public Airport getStartingAirport() { return startingAirport; }

    public Airport getFinalAirport() { return finalAirport; }

    public Date getCreationDate() { return creationDate; }

    public boolean isPaymentCompleted() { return paymentCompleted; }
}