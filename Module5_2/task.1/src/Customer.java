class Customer extends Thread {
    private SeatReservation seatReservation;
    private int id;
    private int tickets;

    public Customer(SeatReservation seatReservation, int id) {
        this.seatReservation = seatReservation;
        this.id = id;
        this.tickets = (int) (Math.random() * 3) + 1;
    }

    public void run() {
        if (seatReservation.reserve(tickets)) {
            System.out.println("Customer " + id + " reserved " + tickets + " tickets");
        } else {
            System.out.println("Customer " + id + " couldn't reserve " + tickets + " tickets");
        }
    }
}
