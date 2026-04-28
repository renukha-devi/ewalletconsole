package ewallet.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Transaction {

    private static int txCounter = 9000;

    private int transaction_id;
    private int wallet_id;
    private int user_id;
    private String transaction_type;
    private double transaction_amount;
    private LocalDate transaction_date;
    private LocalTime transaction_time;
    private String transaction_status;
    private String transaction_reference;
    private String transaction_mode;

    // Constructor
    public Transaction(int walletId, int userId, String type, double amount) {
        this.transaction_id = ++txCounter;
        this.wallet_id = walletId;
        this.user_id = userId;
        this.transaction_type = type;
        this.transaction_amount = amount;
        this.transaction_date = LocalDate.now();
        this.transaction_time = LocalTime.now();
        this.transaction_status = "SUCCESS";
        this.transaction_reference = "TXN" + transaction_id;
        this.transaction_mode = "WALLET";
    }

    // GETTERS (useful for file writing / display)
    public int getTransactionId() {
        return transaction_id;
    }

    public int getUserId() {
        return user_id;
    }

    public String getTransactionType() {
        return transaction_type;
    }

    public double getTransactionAmount() {
        return transaction_amount;
    }

    public String getTransactionReference() {
        return transaction_reference;
    }
}
