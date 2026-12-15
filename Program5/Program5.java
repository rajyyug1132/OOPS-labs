public class Program5 {
    public static void main(String[] args) {
        System.out.println("Name: Yyug Mohapatro");
        System.out.println("=== Program 5: Railway Reservation System ===\n");

        Reservation train = new Reservation(10); // coach with 10 seats

        // Each request: { passenger name, seat number as typed by the user }
        String[][] requests = {
            { "Rahul", "4" },
            { "Priya", "7" },
            { "Arjun", "4" },   // already booked
            { "Meera", "15" },  // invalid seat number
            { "Kiran", "abc" }, // incorrect input
            { "Sneha", "9" }
        };

        int txn = 1;
        for (String[] r : requests) {
            System.out.println("Transaction " + txn + ": " + r[0] + " requests seat \"" + r[1] + "\"");
            boolean success = false;
            try {
                int seatNo = Integer.parseInt(r[1]);
                train.reserveSeat(seatNo, r[0]);
                success = true;
            } catch (NumberFormatException e) {
                System.out.println("Error: Incorrect input \"" + r[1] + "\". Seat number must be an integer.");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (SeatAlreadyBookedException e) {
                System.out.println("SeatAlreadyBookedException: " + e.getMessage());
            } finally {
                System.out.println("Transaction " + txn + " completed - Status: " +
                        (success ? "SUCCESS" : "FAILED") + "\n");
                txn++;
            }
        }
        System.out.println("\nName: Yyug Mohapatro | USN: 1BM25CS321");
    }
}
