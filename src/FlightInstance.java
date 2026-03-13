
import java.util.Date;
import java.util.ArrayList;
import java.util.List;

public class FlightInstance {
    private Date departureTime;
    private String gate;
    private FlightStatus status;
    private Aircraft aircraft;
    private Flight flight;
    private List<FlightReservation> reservations;

    public FlightInstance(Date departureTime, String gate, Aircraft aircraft, Flight flight) {
        this.departureTime = departureTime;
        this.gate = gate;
        this.aircraft = aircraft;
        this.flight = flight;
        this.status = FlightStatus.SCHEDULED;
        this.reservations = new ArrayList<>();

        aircraft.addFlightInstance(this);
        flight.addFlightInstance(this);
    }

    public boolean cancel() {
        this.status = FlightStatus.CANCELLED;
        // Notify all passengers with reservations
        for (FlightReservation reservation : reservations) {
            reservation.setStatus(ReservationStatus.CANCELLED);
            // In real system, would send notifications here
        }
        return true;
    }

    public void updateStatus(FlightStatus status) {
        this.status = status;
        // Notify all passengers of status change
        for (FlightReservation reservation : reservations) {
            // In real system, would send notifications here
            System.out.println("Notification: Flight " + flight.getFlightNumber() +
                    " status updated to " + status);
        }
    }

    public boolean addReservation(FlightReservation reservation) {
        return reservations.add(reservation);
    }

    // Getters and Setters
    public Date getDepartureTime() { return departureTime; }
    public void setDepartureTime(Date departureTime) { this.departureTime = departureTime; }

    public String getGate() { return gate; }
    public void setGate(String gate) { this.gate = gate; }

    public FlightStatus getStatus() { return status; }

    public Aircraft getAircraft() { return aircraft; }
    public void setAircraft(Aircraft aircraft) { this.aircraft = aircraft; }

    public Flight getFlight() { return flight; }

    public List<FlightReservation> getReservations() { return reservations; }
}