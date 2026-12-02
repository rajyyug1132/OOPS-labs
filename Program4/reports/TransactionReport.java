package reports;

import transaction.Account;

public class TransactionReport {
    private int deposits = 0, withdrawals = 0, failed = 0;

    public void recordDeposit() {
        deposits++;
    }

    public void recordWithdrawal(boolean success) {
        if (success) withdrawals++;
        else failed++;
    }

    public void generateReport(Account acc) {
        System.out.println("========= Transaction Report =========");
        System.out.println("Account Number       : " + acc.getAccountNumber());
        System.out.println("Deposits made        : " + deposits);
        System.out.println("Withdrawals made     : " + withdrawals);
        System.out.println("Failed transactions  : " + failed);
        System.out.println("Closing Balance      : Rs." + acc.getBalance());
        System.out.println("======================================");
    }
}
