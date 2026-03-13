public class Admin extends Person {

    public Admin(String name, Address address, String email, String phone, Account account) {
        super(name, address, email, phone, account);
    }

    public void addAircraft(Aircraft aircraft) {
        System.out.println("Aircraft " + aircraft.getName() + " added by admin " + getName());
    }

    public void addFlight(Flight flight) {
        System.out.println("Flight " + flight.getFlightNumber() + " added by admin " + getName());
    }

    public void cancelFlight(Flight flight) {
        System.out.println("Flight " + flight.getFlightNumber() + " cancelled by admin " + getName());
    }
}