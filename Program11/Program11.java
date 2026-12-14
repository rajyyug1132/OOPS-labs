import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

// Generic class: T1 = Patient ID type, T2 = Doctor Assigned type
class PatientRecord<T1, T2> {
    private ArrayList<T1> patientIDs = new ArrayList<>();
    private ArrayList<T2> doctors = new ArrayList<>();

    void addRecord(T1 patientID, T2 doctorAssigned) {
        patientIDs.add(patientID);
        doctors.add(doctorAssigned);
        System.out.println("Record added: " + patientID + " -> " + doctorAssigned);
    }

    void displayRecord() {
        if (patientIDs.isEmpty()) {
            System.out.println("No records.");
            return;
        }
        System.out.printf("%-5s %-12s %s%n", "No.", "Patient ID", "Doctor Assigned");
        for (int i = 0; i < patientIDs.size(); i++)
            System.out.printf("%-5d %-12s %s%n", i + 1, patientIDs.get(i), doctors.get(i));
    }
}

public class Program11 {
    public static void main(String[] args) throws IOException {
        System.out.println("Name: Yyug Mohapatro");
        System.out.println("=== Program 11: Hospital Patient Record System (Generics) ===\n");

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // Record with alphanumeric Patient IDs
        PatientRecord<String, String> alphaRecords = new PatientRecord<>();
        System.out.print("How many patients with alphanumeric IDs? ");
        int n1 = Integer.parseInt(br.readLine().trim());
        for (int i = 1; i <= n1; i++) {
            System.out.print("Patient " + i + " - Enter alphanumeric Patient ID: ");
            String id = br.readLine().trim();
            System.out.print("Patient " + i + " - Enter Doctor Name: ");
            String doc = br.readLine().trim();
            alphaRecords.addRecord(id, doc);
        }

        // Record with numeric Patient IDs entered as strings
        PatientRecord<String, String> numericRecords = new PatientRecord<>();
        System.out.print("\nHow many patients with numeric IDs? ");
        int n2 = Integer.parseInt(br.readLine().trim());
        for (int i = 1; i <= n2; i++) {
            String id;
            while (true) {
                System.out.print("Patient " + i + " - Enter numeric Patient ID: ");
                id = br.readLine().trim();
                if (id.matches("\\d+"))
                    break;
                System.out.println("Patient ID must contain digits only. Try again.");
            }
            System.out.print("Patient " + i + " - Enter Doctor Name: ");
            String doc = br.readLine().trim();
            numericRecords.addRecord(id, doc);
        }

        System.out.println("\n--- Records with Alphanumeric Patient IDs ---");
        alphaRecords.displayRecord();
        System.out.println("\n--- Records with Numeric Patient IDs ---");
        numericRecords.displayRecord();

        System.out.println("\nName: Yyug Mohapatro | USN: 1BM25CS321");
    }
}
