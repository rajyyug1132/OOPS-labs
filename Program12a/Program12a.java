import java.util.LinkedList;
import java.util.Scanner;

class BusRoute {
    private LinkedList<String> stops = new LinkedList<>();

    void addAtBeginning(String stop) {
        stops.addFirst(stop);
        System.out.println("\"" + stop + "\" added at the beginning of the route.");
    }

    void addAtEnd(String stop) {
        stops.addLast(stop);
        System.out.println("\"" + stop + "\" added at the end of the route.");
    }

    void addAtPosition(int pos, String stop) {
        if (pos < 1 || pos > stops.size() + 1) {
            System.out.println("Invalid position. Valid positions: 1 to " + (stops.size() + 1) + ".");
            return;
        }
        stops.add(pos - 1, stop);
        System.out.println("\"" + stop + "\" added at position " + pos + ".");
    }

    void removeByName(String stop) {
        if (stops.remove(stop))
            System.out.println("\"" + stop + "\" removed from the route.");
        else
            System.out.println("Bus stop \"" + stop + "\" not found.");
    }

    void removeByPosition(int pos) {
        if (pos < 1 || pos > stops.size()) {
            System.out.println("Invalid position. Route has " + stops.size() + " stop(s).");
            return;
        }
        String removed = stops.remove(pos - 1);
        System.out.println("\"" + removed + "\" at position " + pos + " removed from the route.");
    }

    void search(String stop) {
        int idx = stops.indexOf(stop);
        if (idx == -1)
            System.out.println("Bus stop \"" + stop + "\" not found.");
        else
            System.out.println("Bus stop \"" + stop + "\" found at position " + (idx + 1) + ".");
    }

    void display() {
        if (stops.isEmpty()) {
            System.out.println("Route is empty.");
            return;
        }
        System.out.println("Route (" + stops.size() + " stops):");
        for (int i = 0; i < stops.size(); i++)
            System.out.println("  " + (i + 1) + ". " + stops.get(i));
    }
}

public class Program12a {
    public static void main(String[] args) {
        System.out.println("Name: Yyug Mohapatro");
        System.out.println("=== Program 12a: Bus Route Management System (LinkedList) ===");

        Scanner sc = new Scanner(System.in);
        BusRoute route = new BusRoute();
        int choice;
        do {
            System.out.println("\n1.Add at beginning 2.Add at end 3.Add at position");
            System.out.println("4.Remove by name 5.Remove by position 6.Search 7.Display 8.Exit");
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine().trim());
            switch (choice) {
                case 1:
                    System.out.print("Enter stop name: ");
                    route.addAtBeginning(sc.nextLine().trim());
                    break;
                case 2:
                    System.out.print("Enter stop name: ");
                    route.addAtEnd(sc.nextLine().trim());
                    break;
                case 3:
                    System.out.print("Enter position: ");
                    int pos = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Enter stop name: ");
                    route.addAtPosition(pos, sc.nextLine().trim());
                    break;
                case 4:
                    System.out.print("Enter stop name to remove: ");
                    route.removeByName(sc.nextLine().trim());
                    break;
                case 5:
                    System.out.print("Enter position to remove: ");
                    route.removeByPosition(Integer.parseInt(sc.nextLine().trim()));
                    break;
                case 6:
                    System.out.print("Enter stop name to search: ");
                    route.search(sc.nextLine().trim());
                    break;
                case 7:
                    route.display();
                    break;
                case 8:
                    System.out.println("Exiting.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 8);

        sc.close();
        System.out.println("\nName: Yyug Mohapatro | USN: 1BM25CS321");
    }
}
