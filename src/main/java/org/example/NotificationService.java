package org.example;
public class NotificationService {

    public void sendNotification(String username, String title) {
        System.out.println("Kirim notif ke " + username + ": Buku " + title + " berhasil dipinjam/dikembalikan.");
    }
}