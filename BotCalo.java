public class BotCalo implements Runnable {

    private SistemTiket sistemTarget;

    public BotCalo(SistemTiket sistemTarget) {
        this.sistemTarget = sistemTarget;
    }

    @Override
    public void run() {
        // Setiap bot serakah mencoba membeli 4 tiket sekaligus
        sistemTarget.beliTiket(4, Thread.currentThread().getName());
    }
}