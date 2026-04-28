package ewallet.model;

import java.io.Serializable;
import java.time.LocalDate;

public class RechargeAndBill implements Serializable {

    private static int rechargeCounter = 9000;

    private int recharge_id;
    private int user_id;
    private String service_type;
    private String service_provider;
    private String account_number;
    private double recharge_amount;
    private LocalDate recharge_date;
    private String recharge_status;
    private String recharge_reference;
    private String recharge_mode;
    private double recharge_cashback;
    private String recharge_notes;

    // ✅ THIS CONSTRUCTOR MATCHES EWalletApp
    public RechargeAndBill(int userId,
                           String serviceType,
                           String provider,
                           String accountNumber,
                           double amount) {

        this.recharge_id = ++rechargeCounter;
        this.user_id = userId;
        this.service_type = serviceType;
        this.service_provider = provider;
        this.account_number = accountNumber;
        this.recharge_amount = amount;
        this.recharge_date = LocalDate.now();
        this.recharge_status = "SUCCESS";
        this.recharge_reference = "RCHG" + recharge_id;
        this.recharge_mode = "WALLET";
        this.recharge_cashback = 0.0;
        this.recharge_notes = "Recharge/Bill Payment";
    }

    public int getRechargeId() {
        return recharge_id;
    }

    public double getRechargeAmount() {
        return recharge_amount;
    }
}
