package tugas_praktikum6;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class rata_rata {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        List<Double> bilangan_list = new ArrayList<>();
        double sum = 0;
        int count = 0;
        
        System.out.println("Masukkan bilangan (angka desimal/integer). Ketik 'hitung' untuk selesai.");

        while (true) {
            System.out.print("Bilangan ke-" + (count + 1) + ": ");
            String input = scan.next();
            
            if (input.equalsIgnoreCase("hitung")) {
                break;
            }
            
            try {
                // Penanganan Kesalahan 1: Input bukan bilangan (NumberFormatException)
                double bil = Double.parseDouble(input);
                bilangan_list.add(bil);
                sum += bil;
                count++;
            } catch (NumberFormatException e) {
                System.out.println(">>> ERROR: '" + input + "' bukan bilangan. Input ini diabaikan.");
            }
        }
        
        try {
            if (count == 0) {
                // Penanganan Kesalahan 2: Pembagian dengan nol (ArithmeticException)
                throw new ArithmeticException("Tidak ada bilangan yang dimasukkan. Rata-rata tidak dapat dihitung (Division by Zero).");
            }
            
            double rata_rata = sum / count;
            System.out.println("\n--- Hasil Perhitungan ---");
            System.out.println("Data Bilangan: " + bilangan_list);
            System.out.printf("Rata-rata: %.2f\n", rata_rata);
            
        } catch (ArithmeticException e) {
            System.out.println(">>> ERROR: " + e.getMessage());
        }
    }
}
    

