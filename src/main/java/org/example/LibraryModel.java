package org.example;
import java.util.ArrayList;
import java.util.List;


public class LibraryModel {

    //mengecek ketersediaan buku berdasarkan ID
    public boolean isBookAvailable(String id) {
        // Logika aslinya mungkin query ke database
        return true;
    }

    //mengambil semua buku
    public List<Book> getAllBooks() {
        return new ArrayList<>();
    }

    //fungsi untuk meminjam buku
    public void peminjaman(String title, String username) {
        System.out.println("Buku " + title + " dipinjam oleh " + username);
    }
}