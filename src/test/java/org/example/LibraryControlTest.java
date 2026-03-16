package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LibraryControlTest {

    //membuat Mock dari dependency yang dibutuhkan
    @Mock
    private LibraryModel bookModel;

    @Mock
    private NotificationService notificationService;

    // inject Mock ke dalam class yang sedang kita test
    @InjectMocks
    private LibraryControl control;

    //cek Ketersediaan Buku
    @Test
    void testCekKetersediaanBuku() {
        when(bookModel.isBookAvailable("B01")).thenReturn(true);

        boolean tersedia = control.cekKetersediaanBuku("B01");
        assertTrue(tersedia);

        //memverifikasi bahwa model dipanggil 1 kali
        verify(bookModel, times(1)).isBookAvailable("B01");
    }

    //buku tersedia, fungsi dipanggil
    @Test
    void testProsesPeminjaman_BukuTersedia_PanggilPeminjaman() {
        //simulasi buku sedang tidak dipinjam (tersedia)
        when(bookModel.isBookAvailable("B01")).thenReturn(true);

        control.prosesPeminjamanBuku("B01", "Filosofi Teras", "javian");

        //verifikasi bahwa fungsi peminjaman dipanggil
        verify(bookModel, times(1)).peminjaman("Filosofi Teras", "javian");
    }

    // buku dipinjam, fungsi TIDAK dipanggil ---
    @Test
    void testProsesPeminjaman_BukuTidakTersedia_JanganPanggilPeminjaman() {
        //simulasi buku sedang dipinjam oleh orang lain (tidak tersedia)
        when(bookModel.isBookAvailable("B01")).thenReturn(false);

        control.prosesPeminjamanBuku("B01", "Filosofi Teras", "javian");

        //verifikasi bahwa fungsi peminjaman TIDAK dipanggil (never)
        verify(bookModel, never()).peminjaman(anyString(), anyString());
        //memastikan notifikasi juga tidak terkirim
        verify(notificationService, never()).sendNotification(anyString(), anyString());
    }

    //memastikan Urutan Eksekusi
    @Test
    void testProsesPeminjaman_VerifikasiUrutanInOrder() {
        when(bookModel.isBookAvailable("B01")).thenReturn(true);

        control.prosesPeminjamanBuku("B01", "Filosofi Teras", "javian");

        //membuat objek InOrder untuk memverifikasi urutan pemanggilan
        InOrder inOrder = inOrder(bookModel, notificationService);

        //memverifikasi urutan pemanggilan persis seperti instruksi soal:
        inOrder.verify(bookModel).getAllBooks();
        inOrder.verify(bookModel).peminjaman("Filosofi Teras", "javian");
        inOrder.verify(notificationService).sendNotification("javian", "Filosofi Teras");
    }
}