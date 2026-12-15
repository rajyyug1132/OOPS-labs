// Lab 6: Open ended exercises - user-defined exceptions
// 1. Attendance below 75%      -> "Insufficient Attendance"
// 2. Loan: salary below 15000  -> loan application rejected
// 3. Internal marks below 40   -> "Not Eligible for Examination"
// 4. Age below 18              -> "Not Eligible for Driving Licence"

class InsufficientAttendanceException extends Exception {
    InsufficientAttendanceException(String message) {
        super(message);
    }
}

class LoanRejectedException extends Exception {
    LoanRejectedException(String message) {
        super(message);
    }
}

class NotEligibleForExamException extends Exception {
    NotEligibleForExamException(String message) {
        super(message);
    }
}

class NotEligibleForLicenceException extends Exception {
    NotEligibleForLicenceException(String message) {
        super(message);
    }
}

public class Program6 {
    static void checkAttendance(double percent) throws InsufficientAttendanceException {
        if (percent < 75)
            throw new InsufficientAttendanceException("Insufficient Attendance");
        System.out.println("Attendance " + percent + "%: Eligible");
    }

    static void checkLoan(double salary) throws LoanRejectedException {
        if (salary < 15000)
            throw new LoanRejectedException("Loan application rejected: monthly salary below Rs. 15,000");
        System.out.println("Salary Rs. " + salary + ": Loan application accepted");
    }

    static void checkMarks(int marks) throws NotEligibleForExamException {
        if (marks < 40)
            throw new NotEligibleForExamException("Not Eligible for Examination");
        System.out.println("Internal marks " + marks + ": Eligible for Examination");
    }

    static void checkAge(int age) throws NotEligibleForLicenceException {
        if (age < 18)
            throw new NotEligibleForLicenceException("Not Eligible for Driving Licence");
        System.out.println("Age " + age + ": Eligible for Driving Licence");
    }

    public static void main(String[] args) {
        System.out.println("Name: Yyug Mohapatro");
        System.out.println("=== Program 6: Open Ended Exercises (User-defined Exceptions) ===\n");

        System.out.println("--- 1. Attendance ---");
        double[] attendance = { 82.5, 60 };
        for (double a : attendance) {
            try {
                checkAttendance(a);
            } catch (InsufficientAttendanceException e) {
                System.out.println("Attendance " + a + "%: " + e.getMessage());
            }
        }

        System.out.println("\n--- 2. Bank Loan ---");
        double[] salaries = { 25000, 12000 };
        for (double s : salaries) {
            try {
                checkLoan(s);
            } catch (LoanRejectedException e) {
                System.out.println("Salary Rs. " + s + ": " + e.getMessage());
            }
        }

        System.out.println("\n--- 3. Exam Eligibility ---");
        int[] marks = { 45, 32 };
        for (int m : marks) {
            try {
                checkMarks(m);
            } catch (NotEligibleForExamException e) {
                System.out.println("Internal marks " + m + ": " + e.getMessage());
            }
        }

        System.out.println("\n--- 4. Driving Licence ---");
        int[] ages = { 21, 16 };
        for (int g : ages) {
            try {
                checkAge(g);
            } catch (NotEligibleForLicenceException e) {
                System.out.println("Age " + g + ": " + e.getMessage());
            } finally {
                System.out.println("Licence check completed");
            }
        }

        System.out.println("\nName: Yyug Mohapatro | USN: 1BM25CS321");
    }
}
