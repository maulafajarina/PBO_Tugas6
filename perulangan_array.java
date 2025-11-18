package tugas_praktikum6;

import java.util.Arrays;


public class perulangan_array {
   public static void main(String[] args) {
        int[] age = {12, 4, 5, 2, 6};
        System.out.println("Array age: " + Arrays.toString(age));
        
        // 1. Perulangan Tradisional (menggunakan indeks)
        System.out.println("Perulangan Tradisional (For Loop):");
        for (int i = 0; i < age.length; i++) {
            System.out.println("   Elemen ke-" + i + " (Indeks): " + age[i]);
        }
        
        // 2. Perulangan Enhanced For Loop (For-Each Loop)
        System.out.println("Perulangan Enhanced For Loop (For-Each):");
        for (int nilai : age) {
            System.out.println("   Nilai: " + nilai);
        }
    }
}
    

