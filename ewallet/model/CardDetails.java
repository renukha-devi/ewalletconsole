package ewallet.model;

import java.time.LocalDate;

public class CardDetails {

    private static int cardCounter = 4000;

    private int card_id;
    private int user_id;
    private String card_number;
    private String card_holder_name;
    private LocalDate card_expiry_date;
    private String card_type;
    private String card_status;

    // Constructor
    public CardDetails(int userId,
                       String number,
                       String holder,
                       LocalDate expiryDate,
                       String type) {

        this.card_id = ++cardCounter;
        this.user_id = userId;
        this.card_number = number;
        this.card_holder_name = holder;
        this.card_expiry_date = expiryDate;
        this.card_type = type;
        this.card_status = "ACTIVE";
    }

    // GETTERS
    public int getCardId() {
        return card_id;
    }

    public int getUserId() {
        return user_id;
    }

    public String getCardType() {
        return card_type;
    }

    public String getCardStatus() {
        return card_status;
    }
}
