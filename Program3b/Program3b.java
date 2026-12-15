interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;

    VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    TwoWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Two Wheeler", parkingHours);
    }

    // Rs. 20/hr for first 2 hours, Rs. 10/hr after that
    public double calculateCharge() {
        if (parkingHours <= 2)
            return parkingHours * 20;
        return 2 * 20 + (parkingHours - 2) * 10;
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber + " | Type: " + vehicleType +
                " | Hours: " + parkingHours);
        System.out.println("Total Parking Charge: Rs." + calculateCharge());
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    FourWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Four Wheeler", parkingHours);
    }

    // Rs. 50/hr for first 2 hours, Rs. 30/hr after that
    public double calculateCharge() {
        if (parkingHours <= 2)
            return parkingHours * 50;
        return 2 * 50 + (parkingHours - 2) * 30;
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber + " | Type: " + vehicleType +
                " | Hours: " + parkingHours);
        System.out.println("Total Parking Charge: Rs." + calculateCharge());
    }
}

public class Program3b {
    public static void main(String[] args) {
        System.out.println("Name: Yyug Mohapatro");
        System.out.println("=== Program 3b: Parking Charge (Interface) ===\n");

        ParkingCharge p; // interface reference

        // Runtime polymorphism through the interface reference
        p = new TwoWheeler("KA-05-HX-1234", 5);
        System.out.println("--- Two Wheeler ---");
        p.displayParkingDetails();

        p = new FourWheeler("KA-01-MJ-9876", 4);
        System.out.println("\n--- Four Wheeler ---");
        p.displayParkingDetails();

        p = new TwoWheeler("KA-03-EF-4321", 2);
        System.out.println("\n--- Two Wheeler (within 2 hours) ---");
        p.displayParkingDetails();
        System.out.println("\nName: Yyug Mohapatro | USN: 1BM25CS321");
    }
}
