package ewallet.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Payment {

    private static int paymentCounter = 7000;

    private int payment_id;
    private int transaction_id;
    private double payment_amount;
    private String payment_method;
    private String payment_status;
    private LocalDate payment_date;
    private LocalTime payment_time;

    // Constructor
    public Payment(int transactionId, double amount, String method) {
        this.payment_id = ++paymentCounter;
        this.transaction_id = transactionId;
        this.payment_amount = amount;
        this.payment_method = method;
        this.payment_status = "SUCCESS";
        this.payment_date = LocalDate.now();
        this.payment_time = LocalTime.now();
    }

    // GETTERS
    public int getPaymentId() {
        return payment_id;
    }

    public int getTransactionId() {
        return transaction_id;
    }

    public double getPaymentAmount() {
        return payment_amount;
    }

    public String getPaymentMethod() {
        return payment_method;
    }

    public String getPaymentStatus() {
        return payment_status;
    }
}
