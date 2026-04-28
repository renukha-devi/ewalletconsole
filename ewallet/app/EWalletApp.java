package ewallet.app;

import ewallet.model.*;
import ewallet.util.FileUtil;

import java.util.ArrayList;
import java.util.Scanner;

public class EWalletApp {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<User> users = new ArrayList<>();
    static ArrayList<WalletAccount> wallets = new ArrayList<>();
    static ArrayList<Transaction> transactions = new ArrayList<>();
    static ArrayList<RechargeAndBill> recharges = new ArrayList<>();

    static User loggedInUser = null;

    public static void main(String[] args) {

        initializeFiles();

        while (true) {
            System.out.println("\n===== E-WALLET SYSTEM =====");
            System.out.println("1. User Registration");
            System.out.println("2. User Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> createUser();
                case 2 -> login();
                case 3 -> adminLogin();
                case 4 -> {
                    System.out.println("Thank you for using E-Wallet");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    // ================= FILE INIT =================
    static void initializeFiles() {
        FileUtil.writeToFile("ewallet/data/users.txt", "");
        FileUtil.writeToFile("ewallet/data/wallets.txt", "");
        FileUtil.writeToFile("ewallet/data/transactions.txt", "");
        FileUtil.writeToFile("ewallet/data/recharge.txt", "");
        FileUtil.writeToFile("ewallet/data/payments.txt", "");
        FileUtil.writeToFile("ewallet/data/notifications.txt", "");
    }

    // ================= USER REGISTRATION =================
    static void createUser() {

        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Create Password: ");
        String password = sc.nextLine();

        System.out.print("Set 4-digit PIN: ");
        String pin = sc.nextLine();

        User user = new User(name, email, password, pin);
        WalletAccount wallet = new WalletAccount(user.getUserId());

        users.add(user);
        wallets.add(wallet);

        FileUtil.writeToFile(
                "ewallet/data/users.txt",
                user.getUserId() + "," + name + "," + email + "," + password + "," + pin
        );

        FileUtil.writeToFile(
                "ewallet/data/wallets.txt",
                wallet.getWalletId() + "," + wallet.getUserId() + "," + wallet.getBalance()
        );

        System.out.println(" Account Created Successfully");
        System.out.println("Your User ID: " + user.getUserId());
    }

    // ================= LOGIN =================
    static void login() {

        sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        for (User user : users) {
            if (user.authenticate(email, password, pin)) {
                loggedInUser = user;
                System.out.println(" Login Successful");
                userMenu();
                return;
            }
        }
        System.out.println("Invalid Credentials");
    }

    // ================= USER MENU =================
    static void userMenu() {

        WalletAccount wallet = getWalletByUserId(loggedInUser.getUserId());

        while (true) {
            System.out.println("\n--- USER MENU ---");
            System.out.println("1. Check Wallet Balance");
            System.out.println("2. Add Money");
            System.out.println("3. Send Money");
            System.out.println("4. Recharge / Pay Bills");
            System.out.println("5. Logout");
            System.out.print("Choose option: ");

            int ch = sc.nextInt();

            try {
                switch (ch) {

                    case 1 ->
                            System.out.println("Wallet Balance: ₹" + wallet.getBalance());

                    case 2 -> {
                        System.out.print("Enter Amount: ");
                        double amt = sc.nextDouble();

                        wallet.credit(amt);

                        FileUtil.writeToFile(
                                "ewallet/data/wallets.txt",
                                wallet.getWalletId() + "," +
                                        wallet.getUserId() + "," +
                                        wallet.getBalance()
                        );

                        System.out.println("✅ Money Added Successfully");
                    }

                    case 3 -> sendMoney(wallet);

                    case 4 -> rechargeOrBill(wallet);

                    case 5 -> {
                        loggedInUser = null;
                        System.out.println("Logged out successfully");
                        return;
                    }

                    default -> System.out.println("❌ Invalid option");
                }

            } catch (Exception e) {
                System.out.println(" Error: " + e.getMessage());
            }
        }
    }

    // ================= SEND MONEY =================
    static void sendMoney(WalletAccount senderWallet) throws Exception {

        System.out.print("Enter Receiver User ID: ");
        int receiverId = sc.nextInt();

        WalletAccount receiverWallet = getWalletByUserId(receiverId);

        if (receiverWallet == null) {
            System.out.println(" Receiver not found");
            return;
        }

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        senderWallet.debit(amount);
        receiverWallet.credit(amount);

        FileUtil.writeToFile(
                "ewallet/data/transactions.txt",
                "TRANSFER," + loggedInUser.getUserId() + "," + receiverId + "," + amount
        );

        // Receiver Notification
        Notification n = new Notification(
                receiverId,
                "Money Received",
                "From User ID: " + loggedInUser.getUserId() +
                        " | Rs." + amount + " credited to your wallet"
        );

        n.show();
        FileUtil.saveNotification(n);

        System.out.println("Money Sent Successfully");
    }

    // ================= RECHARGE / BILL =================
    static void rechargeOrBill(WalletAccount wallet) throws Exception {

        sc.nextLine();

        System.out.println("\nSelect Service Type:");
        System.out.println("1. Mobile Recharge");
        System.out.println("2. Electricity Bill");
        int choice = sc.nextInt();
        sc.nextLine();

        String serviceType = (choice == 1) ? "Mobile" : "Electricity";

        System.out.print("Enter Service Provider: ");
        String provider = sc.nextLine();

        System.out.print("Enter Mobile / Account Number: ");
        String accNo = sc.nextLine();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        wallet.debit(amount);

        FileUtil.writeToFile(
                "ewallet/data/recharge.txt",
                loggedInUser.getUserId() + "," +
                        serviceType + "," +
                        provider + "," +
                        accNo + "," +
                        amount
        );

        Notification n = new Notification(
                loggedInUser.getUserId(),
                "Payment Successful",
                serviceType + " payment of Rs." + amount + " completed"
        );

        n.show();
        FileUtil.saveNotification(n);

        System.out.println(  serviceType + " Payment Successful");
    }

    // ================= ADMIN =================
    static void adminLogin() {

        sc.nextLine();

        System.out.print("Enter Admin Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (email.equals("admin@ewallet.com") && pass.equals("admin123")) {
            System.out.println(" Admin Login Successful");
            adminMenu();
        } else {
            System.out.println("❌ Invalid Admin Credentials");
        }
    }

    static void adminMenu() {

        while (true) {

            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. View All Users");
            System.out.println("2. View All Wallets");
            System.out.println("3. View All Transactions");
            System.out.println("4. Logout");
            System.out.println("5. Logout");

            int choice = sc.nextInt();

            switch (choice) {

                case 1 -> users.forEach(u ->
                        System.out.println(u.getUserId() + " - " + u.getUserName()));

                case 2 -> wallets.forEach(w ->
                        System.out.println(w.getWalletId() + " | User " +
                                w.getUserId() + " | ₹" + w.getBalance()));

                case 3 -> System.out.println("Total Transactions: " + transactions.size());

                case 4 -> {
                    System.out.println("Admin logged out successfully");
                    return;
                }

                default -> System.out.println("Invalid option");
            }
        }
    }

    static WalletAccount getWalletByUserId(int userId) {
        for (WalletAccount w : wallets) {
            if (w.getUserId() == userId)
                return w;
        }
        return null;
    }
}
