public class MainWar {
    public static void main(String[] args) throws InterruptedException {
        // Instansiasi satu objek SistemTiket (stok 10 tiket)
        SistemTiket sistemTiket = new SistemTiket();

        // Instansiasi satu objek BotCalo dengan target sistem tiket yang sama
        BotCalo botCalo = new BotCalo(sistemTiket);

        // Ciptakan 3 Thread berbeda, tapi memakai objek BotCalo yang sama
        Thread botA = new Thread(botCalo, "Bot A");
        Thread botB = new Thread(botCalo, "Bot B");
        Thread botC = new Thread(botCalo, "Bot C");

        // Start ketiga thread secara berurutan (tetap berjalan paralel/concurrent)
        botA.start();
        botB.start();
        botC.start();

        // Tunggu semua thread selesai sebelum mencetak hasil akhir
        botA.join();
        botB.join();
        botC.join();

        System.out.println("\n======= HASIL AKHIR ========");
        System.out.println("Sisa tiket final: " + sistemTiket.getTiketTersedia());
    }
}