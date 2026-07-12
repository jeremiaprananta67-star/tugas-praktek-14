public class SistemTiket {

    private int tiketTersedia = 10;

    // Keyword 'synchronized' WAJIB ada di sini karena method ini mengakses dan
    // mengubah state bersama (tiketTersedia) yang dipakai oleh banyak Thread (Bot)
    // secara bersamaan. Tanpa synchronized, beberapa thread bisa lolos pengecekan
    // "if (tiketTersedia >= jumlah)" di waktu yang hampir sama (race condition),
    // sebelum salah satu dari mereka sempat mengurangi nilai tiketTersedia.
    // Akibatnya banyak thread merasa "tiket cukup" padahal sebenarnya tidak,
    // sehingga tiket bisa terjual melebihi stok (overbooked / minus).
    // Dengan synchronized, hanya SATU thread yang boleh masuk dan menjalankan
    // seluruh isi method ini (cek + sleep + kurangi) pada satu waktu (mutual exclusion),
    // sehingga proses cek-lalu-kurangi menjadi atomik dan aman dari race condition.
    public synchronized void beliTiket(int jumlah, String namaBot) {
        System.out.println(namaBot + " mencoba membeli " + jumlah + " tiket. Sisa saat ini: " + tiketTersedia);

        if (tiketTersedia >= jumlah) {
            try {
                //Simulasi jeda proses loading server
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            tiketTersedia -= jumlah;
            System.out.println( namaBot + " BERHASIL membeli " + jumlah + " tiket. Sisa tiket: " + tiketTersedia);
        } else {
            System.out.println( namaBot + " GAGAL membeli " + jumlah + " tiket. Tiket tidak cukup! Sisa tiket: " + tiketTersedia);
        }
    }

    public int getTiketTersedia() {
        return tiketTersedia;
    }
}