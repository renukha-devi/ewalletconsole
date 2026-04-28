package ewallet.model;

import java.time.LocalDate;
import ewallet.util.FileUtil;

public class WalletAccount {

    private static int walletCounter = 5000;

    private int wallet_id;
    private int user_id;
    private double wallet_balance;
    private String wallet_currency;
    private String wallet_status;
    private LocalDate wallet_created_date;
    private LocalDate wallet_updated_date;

    // Constructor
    public WalletAccount(int userId) {
        this.wallet_id = ++walletCounter;
        this.user_id = userId;
        this.wallet_balance = 0.0;
        this.wallet_currency = "INR";
        this.wallet_status = "ACTIVE";
        this.wallet_created_date = LocalDate.now();
    }

    // CREDIT MONEY
    public void credit(double amount) {

        wallet_balance += amount;
        wallet_updated_date = LocalDate.now();

        Notification n = new Notification(user_id,
                "Amount Credited",
                "User ID: " + user_id +
                " | Wallet ID: " + wallet_id +
                " | Rs." + amount + " credited");

        n.show();
        FileUtil.saveNotification(n);
    }

    // DEBIT MONEY
    public void debit(double amount) throws Exception {

        if (wallet_balance < amount) {
            throw new Exception("Insufficient Balance");
        }

        wallet_balance -= amount;
        wallet_updated_date = LocalDate.now();

        Notification n = new Notification(user_id,
                "Amount Debited",
                "User ID: " + user_id +
                " | Wallet ID: " + wallet_id +
                " | Rs." + amount + " debited");

        n.show();
        FileUtil.saveNotification(n);
    }

    // GETTERS
    public int getWalletId() {
        return wallet_id;
    }

    public int getUserId() {
        return user_id;
    }

    public double getBalance() {
        return wallet_balance;
    }
}
