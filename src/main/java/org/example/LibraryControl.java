package org.example;
public class LibraryControl {
    private LibraryModel bookModel;
    private NotificationService notificationService;

    // Constructor Injection buat memudahkan Mocking
    public LibraryControl(LibraryModel bookModel, NotificationService notificationService) {
        this.bookModel = bookModel;
        this.notificationService = notificationService;
    }

    //tambah fungsi untuk cek ketersediaan buku pada controller
    public boolean cekKetersediaanBuku(String id) {
        return bookModel.isBookAvailable(id);
    }

    //fungsi peminjaman lengkap dengan urutan
    public void prosesPeminjamanBuku(String id, String title, String username) {
        //Panggil getAllBooks()
        bookModel.getAllBooks();

        //cek ketersediaan
        if (bookModel.isBookAvailable(id)) {
            //Peminjaman(title, username)
            bookModel.peminjaman(title, username);

            //sendNotification(username, title)
            notificationService.sendNotification(username, title);
        } else {
            System.out.println("Maaf, buku sedang dipinjam oleh orang lain.");
        }
    }
}