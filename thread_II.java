package tugas_praktikum6;

public class thread_II {
    public static void main(String[] args) {
        final int JUMLAH_SUB_THREAD = 4;
        
        System.out.println("Thread Utama: " + Thread.currentThread().getName() + " dimulai.");

        // Thread Anak (menggunakan Runnable/lambda)
        Thread threadAnak = new Thread(() -> {
            System.out.println("Thread Anak: " + Thread.currentThread().getName() + " (Dimulai) ");
            
            // Thread Anak menciptakan Sub-Threads
            for (int i = 1; i <= JUMLAH_SUB_THREAD; i++) {
                final int threadId = i;
                Thread subThread = new Thread(() -> {
                    System.out.println("  [Sub-Thread-" + threadId + "] Sedang bekerja...");
                    try {
                        Thread.sleep(300); // Simulasi kerja
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    System.out.println("  [Sub-Thread-" + threadId + "] Selesai.");
                }, "SubThread-" + i);
                
                subThread.start();
            }
            System.out.println("Thread Anak: Selesai menciptakan sub-thread.");

        }, "Thread-Anak-Utama");

        threadAnak.start();

        try {
            threadAnak.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("\nThread Utama: Selesai.");
    }
}
    

