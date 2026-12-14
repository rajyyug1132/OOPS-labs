import java.util.ArrayList;
import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String usn;
    String name;
    Integer marks;        // wrapper object
    Result resultStatus;

    Student(String usn, String name, int m) {
        this.usn = usn;
        this.name = name;
        this.marks = m;   // autoboxing: int -> Integer
        this.resultStatus = findResult();
    }

    Result findResult() {
        int m = marks;    // unboxing: Integer -> int
        if (m == -1)
            return Result.ABSENT;
        else if (m >= 40)
            return Result.PASS;
        else
            return Result.FAIL;
    }

    void display() {
        String shown = (marks == -1) ? "-" : marks.toString();
        System.out.printf("%-12s %-10s %-6s %s%n", usn, name, shown, resultStatus);
    }
}

public class Program10 {
    public static void main(String[] args) {
        System.out.println("Name: Yyug Mohapatro");
        System.out.println("=== Program 10: Online Examination Result System ===\n");

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = Integer.parseInt(sc.nextLine().trim());

        ArrayList<Student> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Student " + (i + 1) + " ---");
            System.out.print("Enter USN: ");
            String usn = sc.nextLine().trim();
            System.out.print("Enter Name: ");
            String name = sc.nextLine().trim();
            int m;
            while (true) {
                System.out.print("Enter Marks (0-100, -1 if absent): ");
                m = Integer.parseInt(sc.nextLine().trim());
                if (m >= -1 && m <= 100)
                    break;
                System.out.println("Invalid marks. Try again.");
            }
            list.add(new Student(usn, name, m));
        }

        System.out.println("\n--- Examination Results ---");
        System.out.printf("%-12s %-10s %-6s %s%n", "USN", "Name", "Marks", "Result");
        for (Student s : list)
            s.display();

        // Unboxing while calculating: Integer objects used in arithmetic
        Integer total = 0;      // autoboxing
        Integer appeared = 0;
        int[] count = new int[Result.values().length];
        for (Student s : list) {
            count[s.resultStatus.ordinal()]++;
            if (s.resultStatus != Result.ABSENT) {
                total = total + s.marks;    // unbox, add, box again
                appeared++;                 // unbox, increment, box again
            }
        }

        System.out.println();
        for (Result r : Result.values())
            System.out.println(r + " : " + count[r.ordinal()]);
        if (appeared > 0) {
            double avg = (double) total / appeared;   // unboxing
            System.out.printf("Average marks of students who appeared: %.2f%n", avg);
        }

        sc.close();
        System.out.println("\nName: Yyug Mohapatro | USN: 1BM25CS321");
    }
}
