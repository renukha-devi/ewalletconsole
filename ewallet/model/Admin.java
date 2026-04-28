package ewallet.model;

import java.time.LocalDate;

public class Admin extends User {

    private String admin_role;
    private String admin_status;
    private LocalDate admin_created_date;

    // Admin constructor
    public Admin(String email, String password) {
        super("ADMIN", email, password, "1234");
        this.admin_role = "SYSTEM_ADMIN";
        this.admin_status = "ACTIVE";
        this.admin_created_date = LocalDate.now();
    }

    // METHOD OVERRIDING (polymorphism)
    @Override
    public boolean authenticate(String email, String password, String pin) {
        // Admin login does not require PIN
        return user_email.equals(email) && user_password.equals(password);
    }

    // GETTERS
    public String getAdminRole() {
        return admin_role;
    }

    public String getAdminStatus() {
        return admin_status;
    }
}
