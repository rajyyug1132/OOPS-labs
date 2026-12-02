public class Reservation {
    private boolean[] seats;

    public Reservation(int totalSeats) {
        seats = new boolean[totalSeats + 1]; // seats numbered 1..totalSeats
    }

    public void reserveSeat(int seatNo, String passenger) throws SeatAlreadyBookedException {
        if (seatNo < 1 || seatNo >= seats.length)
            throw new ArrayIndexOutOfBoundsException("Invalid seat number " + seatNo +
                    " (valid: 1 to " + (seats.length - 1) + ")");
        if (seats[seatNo])
            throw new SeatAlreadyBookedException("Seat " + seatNo + " is already booked.");
        seats[seatNo] = true;
        System.out.println("Seat " + seatNo + " reserved for " + passenger + ".");
    }
}
