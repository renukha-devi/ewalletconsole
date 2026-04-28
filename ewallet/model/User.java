package ewallet.model;

import java.time.LocalDate;

public class User {

    private static int userCounter = 1000;

    private int user_id;
    private String user_name;
    private String user_email;
    private String user_password;
    private String user_pin;
    private String user_status;
    private LocalDate user_created_date;

    // Constructor
    public User(String name, String email, String password, String pin) {
        this.user_id = ++userCounter;
        this.user_name = name;
        this.user_email = email;
        this.user_password = password;
        this.user_pin = pin;
        this.user_status = "ACTIVE";
        this.user_created_date = LocalDate.now();
    }

    // Authentication
    public boolean authenticate(String email, String password, String pin) {
        return user_email.equals(email)
                && user_password.equals(password)
                && user_pin.equals(pin);
    }

    // Getters
    public int getUserId() {
        return user_id;
    }

    public String getUserName() {
        return user_name;
    }

    public String getUserEmail() {
        return user_email;
    }

    public String getUserStatus() {
        return user_status;
    }
}
