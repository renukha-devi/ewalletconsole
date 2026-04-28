package ewallet.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Notification {

    private static int notificationCounter = 8000;

    private int notificationId;
    private int userId;
    private String title;
    private String message;
    private LocalDate date;
    private LocalTime time;

    // Constructor
    public Notification(int userId, String title, String message) {
    this.notificationId = ++notificationCounter;
    this.userId = userId;
    this.title = title;
    this.message = message;
    this.date = LocalDate.now();
    this.time = LocalTime.now().withNano(0); // removes nanoseconds
}


    // Display Notification
    public void show() {
    System.out.println(" [" + date + " " + time + "] "
            + title + " - " + message);
}

    // Getters
    public int getNotificationId() {
        return notificationId;
    }

    public int getUserId() {
        return userId;
    }

    public String getTitle() {
        return title;
    }

    public String getMessage() {
        return message;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }
}
