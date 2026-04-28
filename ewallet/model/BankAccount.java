package ewallet.model;

import java.time.LocalDate;

public class BankAccount {

    private static int bankCounter = 3000;

    private int bank_account_id;
    private int user_id;
    private String bank_name;
    private String bank_account_number;
    private double bank_balance;
    private String bank_status;
    private LocalDate bank_linked_date;

    // Constructor
    public BankAccount(int userId, String bankName, String accNo, double balance) {
        this.bank_account_id = ++bankCounter;
        this.user_id = userId;
        this.bank_name = bankName;
        this.bank_account_number = accNo;
        this.bank_balance = balance;
        this.bank_status = "ACTIVE";
        this.bank_linked_date = LocalDate.now();
    }

    // Debit money from bank (used for wallet top-up)
    public boolean debit(double amount) {
        if (bank_balance >= amount) {
            bank_balance -= amount;
            return true;
        }
        return false;
    }

    // GETTERS
    public int getBankAccountId() {
        return bank_account_id;
    }

    public int getUserId() {
        return user_id;
    }

    public double getBankBalance() {
        return bank_balance;
    }
}
