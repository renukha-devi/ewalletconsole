package ewallet.util;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import ewallet.model.Notification;

public class FileUtil {

    // Common Write Method (Append Mode)
    public static void writeToFile(String path, String data) {
        FileWriter fw = null;

        try {
            File file = new File(path);

            // Create parent directories if not exist
            if (file.getParentFile() != null && !file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }

            // Create file if not exist
            if (!file.exists()) {
                file.createNewFile();
            }

            // Open file in append mode
            fw = new FileWriter(file, true);

            if (data != null && !data.trim().isEmpty()) {
                fw.write(data + System.lineSeparator());
            }

        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        } finally {
            try {
                if (fw != null) {
                    fw.close();
                }
            } catch (IOException e) {
                System.out.println("Error closing file: " + e.getMessage());
            }
        }
    }

    // ------------------------------------
    // Notification Save Method
    // ------------------------------------
    public static void saveNotification(Notification notification) {

        String notificationData =
                notification.getNotificationId() + "," +
                notification.getUserId() + "," +
                notification.getTitle() + "," +
                notification.getMessage() + "," +
                notification.getDate() + "," +
                notification.getTime();

        // ✅ Consistent Path (VERY IMPORTANT)
        writeToFile("ewallet/data/notifications.txt", notificationData);
    }
}
