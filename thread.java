package tugas_praktikum6;

public class thread {
    static class MyThread extends Thread {
        private String namaThread;

        public MyThread(String namaThread) {
            this.namaThread = namaThread;
            System.out.println("Objek Thread '" + namaThread + "' dibuat.");
        }
        @Override
        public void run() {
            System.out.println("Thread '" + namaThread + "' mulai dieksekusi.");
            try {
                for (int i = 1; i <= 3; i++) {
                    System.out.println("  [" + namaThread + "] Iterasi: " + i);
                    Thread.sleep(500); // Jeda 500ms
                }
            } catch (InterruptedException e) {
                System.out.println("Thread '" + namaThread + "' terinterupsi.");
            }
            System.out.println("Thread '" + namaThread + "' selesai.");
        }
    }

    public static void main(String[] args) {
        // Menciptakan objek thread baru
        MyThread thread1 = new MyThread("Pewaris-1");
        MyThread thread2 = new MyThread("Pewaris-2");
        
        // Memanggil start() untuk memulai eksekusi thread secara paralel
        thread1.start(); 
        thread2.start();
        
        System.out.println("Thread Utama selesai memanggil start() untuk thread anak.");
    }
}
    

