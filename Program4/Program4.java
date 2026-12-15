import transaction.Account;
import reports.TransactionReport;

public class Program4 {
    public static void main(String[] args) {
        System.out.println("Name: Yyug Mohapatro");
        System.out.println("=== Program 4: Packages (transaction & reports) ===\n");

        Account acc = new Account(1001234567L, 5000.0);
        TransactionReport report = new TransactionReport();

        System.out.println("Opening Balance: Rs." + acc.getBalance() + "\n");

        acc.deposit(2500.0);
        report.recordDeposit();

        report.recordWithdrawal(acc.withdraw(1200.0));
        report.recordWithdrawal(acc.withdraw(10000.0)); // fails

        acc.deposit(800.0);
        report.recordDeposit();

        System.out.println();
        report.generateReport(acc);
        System.out.println("\nName: Yyug Mohapatro | USN: 1BM25CS321");
    }
}
