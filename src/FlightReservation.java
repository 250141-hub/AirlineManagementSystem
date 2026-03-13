import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class FlightReservation {
    private String reservationNumber;
    private FlightInstance flight;
    private Map<Passenger, FlightSeat> seatMap;
    private Date creationDate;
    private ReservationStatus status;
    private double totalFare;

    public FlightReservation(String reservationNumber, FlightInstance flight) {
        this.reservationNumber = reservationNumber;
        this.flight = flight;
        this.seatMap = new HashMap<>();
        this.creationDate = new Date();
        this.status = ReservationStatus.PENDING;
        this.totalFare = 0.0;
    }

    public static FlightReservation fetchReservationDetails(String reservationNumber) {
        // In a real system, this would query a database
        System.out.println("Fetching reservation details for: " + reservationNumber);
        return null; // Placeholder
    }

    public boolean addPassenger(Passenger passenger, FlightSeat seat) {
        if (seat.isAvailable()) {
            seatMap.put(passenger, seat);
            seat.setAvailable(false);
            totalFare += seat.getFare();
            return true;
        }
        return false;
    }

    public List<Passenger> getPassengers() {
        return new ArrayList<>(seatMap.keySet());
    }

    public boolean cancel() {
        this.status = ReservationStatus.CANCELLED;
        // Free up seats
        for (FlightSeat seat : seatMap.values()) {
            seat.setAvailable(true);
        }
        return true;
    }

    public void confirm() {
        this.status = ReservationStatus.CONFIRMED;
        flight.addReservation(this);
    }

    // Getters and Setters
    public String getReservationNumber() { return reservationNumber; }

    public FlightInstance getFlight() { return flight; }

    public Map<Passenger, FlightSeat> getSeatMap() { return seatMap; }

    public Date getCreationDate() { return creationDate; }

    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }

    public double getTotalFare() { return totalFare; }
}