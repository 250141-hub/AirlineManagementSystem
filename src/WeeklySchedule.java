import java.sql.Time;

public class WeeklySchedule {
    private int dayOfWeek; // 1-7, where 1 = Monday
    private Time departureTime;

    public WeeklySchedule(int dayOfWeek, Time departureTime) {
        this.dayOfWeek = dayOfWeek;
        this.departureTime = departureTime;
    }

    // Getters and Setters
    public int getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(int dayOfWeek) { this.dayOfWeek = dayOfWeek; }

    public Time getDepartureTime() { return departureTime; }
    public void setDepartureTime(Time departureTime) { this.departureTime = departureTime; }
}