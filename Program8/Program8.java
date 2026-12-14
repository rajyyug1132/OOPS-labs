import java.util.Scanner;

public class Program8 {
    static final String VALID_DOMAIN = "bmsce.ac.in";

    public static void main(String[] args) {
        System.out.println("Name: Yyug Mohapatro");
        System.out.println("=== Program 8: Student Email String Operations ===\n");

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student email address: ");
        String raw = sc.nextLine();
        String email = raw.trim(); // work on the trimmed address

        // 1. Length
        System.out.println("\n1. Length of email address: " + email.length());

        // 2. Username (before @) and 3. Domain (after @)
        int at = email.indexOf('@');
        if (at == -1) {
            System.out.println("Invalid email address: '@' symbol not found.");
            sc.close();
            return;
        }
        String username = email.substring(0, at);
        String domain = email.substring(at + 1);
        System.out.println("2. Username: " + username);
        System.out.println("3. Domain name: " + domain);
        if (domain.equalsIgnoreCase(VALID_DOMAIN))
            System.out.println("   Domain matches \"" + VALID_DOMAIN + "\": email belongs to the institution.");
        else
            System.out.println("   Domain does not match \"" + VALID_DOMAIN + "\": email does not belong to the institution.");

        // 4. Lowercase
        String lower = email.toLowerCase();
        System.out.println("4. Email in lowercase: " + lower);

        // 5. Starts with a given prefix
        System.out.print("5. Enter prefix to check (e.g. registration number): ");
        String prefix = sc.nextLine().trim();
        if (lower.startsWith(prefix.toLowerCase()))
            System.out.println("   Email starts with \"" + prefix + "\".");
        else
            System.out.println("   Email does not start with \"" + prefix + "\".");

        // 6. Ends with the valid domain
        System.out.println("6. Ends with \"" + VALID_DOMAIN + "\": " + lower.endsWith(VALID_DOMAIN));

        // 7. Replace domain
        System.out.println("7. Updated email: " + lower.replace(VALID_DOMAIN, "cse." + VALID_DOMAIN));

        // 8. Contains a character or sequence
        System.out.print("8. Enter character/sequence to search for: ");
        String seq = sc.nextLine();
        if (lower.contains(seq.toLowerCase()))
            System.out.println("   Email contains \"" + seq + "\".");
        else
            System.out.println("   Email does not contain \"" + seq + "\".");

        // 9. Trim leading and trailing spaces
        System.out.println("9. Email as entered : [" + raw + "]");
        System.out.println("   Email after trim(): [" + email + "]");

        // 10. Compare two emails ignoring case
        System.out.print("10. Enter first email to compare : ");
        String e1 = sc.nextLine().trim();
        System.out.print("    Enter second email to compare: ");
        String e2 = sc.nextLine().trim();
        if (e1.equalsIgnoreCase(e2))
            System.out.println("    Both email addresses are identical (ignoring case).");
        else
            System.out.println("    The email addresses are different.");

        sc.close();
        System.out.println("\nName: Yyug Mohapatro | USN: 1BM25CS321");
    }
}
