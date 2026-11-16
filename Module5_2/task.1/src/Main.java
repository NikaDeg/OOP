public class Main {
    static final int allSeats = 12;
    static final int allCustomers = 15;

    public static void main(String[] args) {
        SeatReservation seatReservation = new SeatReservation(allSeats);
        Customer[] customers = new Customer[allCustomers];

        for (int i = 0; i < allCustomers; i++) {
            customers[i] = new Customer(seatReservation, i+1);
            customers[i].start();
        }


        for (int i = 0; i < allCustomers; i++) {
            try {
                customers[i].join();
            } catch (InterruptedException e) {
            }
        }
        System.out.println("Free seats left: " + seatReservation.getAvailableSeats());
    }
}