class BusReservation {
    private final int totalSeats;
    private final String[] seatOwner; // seat number -> passenger (null = free)

    BusReservation(int totalSeats) {
        this.totalSeats = totalSeats;
        seatOwner = new String[totalSeats + 1]; // seats numbered 1..totalSeats
    }

    // NOT synchronized: several threads can see the seat as free at the same time
    void bookSeatUnsafe(int seatNo, String customer) {
        if (seatOwner[seatNo] == null) {
            System.out.println(customer + " sees seat " + seatNo + " is available...");
            pause(); // time gap between checking and booking
            seatOwner[seatNo] = customer;
            System.out.println(customer + ": seat " + seatNo + " booked successfully.");
        } else {
            System.out.println(customer + ": seat " + seatNo + " is already booked by " + seatOwner[seatNo] + ".");
        }
    }

    // synchronized: only one thread can check and book at a time
    synchronized void bookSeatSafe(int seatNo, String customer) {
        if (seatOwner[seatNo] == null) {
            System.out.println(customer + " sees seat " + seatNo + " is available...");
            pause();
            seatOwner[seatNo] = customer;
            System.out.println(customer + ": seat " + seatNo + " booked successfully.");
        } else {
            System.out.println(customer + ": seat " + seatNo + " is already booked by " + seatOwner[seatNo] + ".");
        }
    }

    String ownerOf(int seatNo) {
        return seatOwner[seatNo];
    }

    private void pause() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class Customer extends Thread {
    private final BusReservation bus;
    private final int seatNo;
    private final boolean useSync;

    Customer(String name, BusReservation bus, int seatNo, boolean useSync) {
        super(name);
        this.bus = bus;
        this.seatNo = seatNo;
        this.useSync = useSync;
    }

    public void run() {
        if (useSync)
            bus.bookSeatSafe(seatNo, getName());
        else
            bus.bookSeatUnsafe(seatNo, getName());
    }
}

public class Program9 {
    static void simulate(boolean useSync) throws InterruptedException {
        BusReservation bus = new BusReservation(40);
        int seat = 12;
        String[] customers = { "Rahul", "Priya", "Arjun" };

        Customer[] threads = new Customer[customers.length];
        for (int i = 0; i < customers.length; i++)
            threads[i] = new Customer(customers[i], bus, seat, useSync);
        for (Customer t : threads)
            t.start();
        for (Customer t : threads)
            t.join();

        System.out.println("Final owner of seat " + seat + ": " + bus.ownerOf(seat));
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Name: Yyug Mohapatro");
        System.out.println("=== Program 9: Bus Reservation System (Synchronization) ===\n");

        System.out.println("--- Case 1: Without synchronization (race condition) ---");
        simulate(false);
        System.out.println("Seat 12 was booked for more than one customer (race condition).\n");

        System.out.println("--- Case 2: With synchronization ---");
        simulate(true);
        System.out.println("Seat 12 was booked for only one customer.");

        System.out.println("\nName: Yyug Mohapatro | USN: 1BM25CS321");
    }
}
