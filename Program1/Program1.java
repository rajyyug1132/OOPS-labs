import java.util.Scanner;

class Student {
    String usn;
    String name;

    // Accepts student details from the keyboard
    void accept(Scanner sc) {
        System.out.print("Enter USN: ");
        usn = sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
    }

    // Displays student details
    void display() {
        System.out.println("USN: " + usn + " | Name: " + name);
    }
}

public class Program1 {
    public static void main(String[] args) {
        System.out.println("Name: Yyug Mohapatro");
        System.out.println("=== Program 1: Student Class ===\n");

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = Integer.parseInt(sc.nextLine());

        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Enter details of Student " + (i + 1) + " ---");
            students[i] = new Student();
            students[i].accept(sc);
        }

        System.out.println("\n--- Student Details ---");
        for (Student s : students)
            s.display();

        System.out.println("\nName: Yyug Mohapatro | USN: 1BM25CS321");

        sc.close();
    }
}
