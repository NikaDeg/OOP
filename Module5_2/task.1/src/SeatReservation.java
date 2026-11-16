public class SeatReservation {
    private int availableSeats;

    public SeatReservation(int seats) {
        availableSeats = seats;
    }

    public synchronized boolean reserve(int tickets) {
        if (availableSeats >= tickets) {
            availableSeats -= tickets;
            return true;
        }
        return false;
    }

    public synchronized int getAvailableSeats() {
        return availableSeats;
    }
}
