package ewallet.model;

import java.time.LocalDate;

public class Merchant {

    private static int merchantCounter = 6000;

    private int merchant_id;
    private String merchant_name;
    private String merchant_category;
    private String merchant_status;
    private LocalDate merchant_joined_date;

    // Constructor (used internally for recharge / bill payment)
    public Merchant(String name, String category) {
        this.merchant_id = ++merchantCounter;
        this.merchant_name = name;
        this.merchant_category = category;
        this.merchant_status = "ACTIVE";
        this.merchant_joined_date = LocalDate.now();
    }

    // GETTERS
    public int getMerchantId() {
        return merchant_id;
    }

    public String getMerchantName() {
        return merchant_name;
    }

    public String getMerchantCategory() {
        return merchant_category;
    }
}
