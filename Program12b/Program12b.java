import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

class Student {
    String usn;
    String name;
    String branch;
    double cgpa;

    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    public String toString() {
        return String.format("%-12s %-10s %-7s %.2f", usn, name, branch, cgpa);
    }
}

class PlacementRegistry {
    private ArrayList<Student> list = new ArrayList<>();
    private HashMap<String, Student> map = new HashMap<>();

    void register(Student s) {
        if (map.containsKey(s.usn)) {
            System.out.println("USN " + s.usn + " is already registered.");
            return;
        }
        list.add(s);
        map.put(s.usn, s);
        System.out.println(s.name + " (" + s.usn + ") registered successfully.");
    }

    void search(String usn) {
        Student s = map.get(usn);
        if (s == null)
            System.out.println("No student with USN " + usn + ".");
        else
            System.out.println("Found: " + s);
    }

    void remove(String usn) {
        Student s = map.remove(usn);
        if (s == null) {
            System.out.println("No student with USN " + usn + ".");
            return;
        }
        list.remove(s);
        System.out.println(s.name + " (" + usn + ") removed.");
    }

    void displayAll() {
        if (list.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        System.out.printf("%-12s %-10s %-7s %s%n", "USN", "Name", "Branch", "CGPA");
        Iterator<Student> it = list.iterator();
        while (it.hasNext())
            System.out.println(it.next());
        System.out.println("Total registered: " + list.size());
    }
}

public class Program12b {
    public static void main(String[] args) {
        System.out.println("Name: Yyug Mohapatro");
        System.out.println("=== Program 12b: College Placement Registration System ===");

        Scanner sc = new Scanner(System.in);
        PlacementRegistry reg = new PlacementRegistry();
        int choice;
        do {
            System.out.println("\n1.Register 2.Search by USN 3.Remove 4.Display all 5.Exit");
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine().trim());
            switch (choice) {
                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine().trim().toUpperCase();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine().trim();
                    System.out.print("Enter CGPA: ");
                    double cgpa = Double.parseDouble(sc.nextLine().trim());
                    if (cgpa < 0 || cgpa > 10)
                        System.out.println("Invalid CGPA. It must be between 0 and 10.");
                    else
                        reg.register(new Student(usn, name, branch, cgpa));
                    break;
                case 2:
                    System.out.print("Enter USN to search: ");
                    reg.search(sc.nextLine().trim().toUpperCase());
                    break;
                case 3:
                    System.out.print("Enter USN to remove: ");
                    reg.remove(sc.nextLine().trim().toUpperCase());
                    break;
                case 4:
                    reg.displayAll();
                    break;
                case 5:
                    System.out.println("Exiting.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);

        sc.close();
        System.out.println("\nName: Yyug Mohapatro | USN: 1BM25CS321");
    }
}
