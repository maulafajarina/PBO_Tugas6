package tugas_praktikum6;

import java.util.InputMismatchException;
import java.util.Scanner;

public class matriks {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int baris = 0, kolom = 0;
        
        try {
            System.out.print("Masukkan jumlah baris (m): ");
            baris = scan.nextInt();
            System.out.print("Masukkan jumlah kolom (n): ");
            kolom = scan.nextInt();
            
            if (baris <= 0 || kolom <= 0) {
                System.out.println("Ukuran matriks harus positif.");
                return;
            }
            
            int[][] matriksA = new int[baris][kolom];
            int[][] matriksB = new int[baris][kolom];
            int[][] matriksC = new int[baris][kolom]; // Matriks Hasil

            // Fungsi Helper untuk Input Matriks
            inputMatriks(scan, matriksA, "A");
            inputMatriks(scan, matriksB, "B");

            // Penjumlahan Matriks C = A + B
            for (int i = 0; i < baris; i++) {
                for (int j = 0; j < kolom; j++) {
                    matriksC[i][j] = matriksA[i][j] + matriksB[i][j];
                }
            }

            // Tampilkan Hasil
            System.out.println("\n--- Hasil Penjumlahan Matriks A + B ---");
            tampilkanMatriks(matriksC);

        } catch (InputMismatchException e) {
            System.out.println("Input Error: Masukkan harus berupa bilangan integer.");
        } catch (NegativeArraySizeException e) {
            System.out.println("Error: Ukuran matriks tidak boleh negatif.");
        }
    }

    // Metode untuk input matriks
    private static void inputMatriks(Scanner scan, int[][] matriks, String nama) {
        System.out.println("\nInput Matriks " + nama + " (" + matriks.length + "x" + matriks[0].length + "):");
        for (int i = 0; i < matriks.length; i++) {
            for (int j = 0; j < matriks[0].length; j++) {
                System.out.printf("%s[%d][%d]: ", nama, i, j);
                matriks[i][j] = scan.nextInt();
            }
        }
    }
    
    // Metode untuk menampilkan matriks
    private static void tampilkanMatriks(int[][] matriks) {
        for (int i = 0; i < matriks.length; i++) {
            for (int j = 0; j < matriks[0].length; j++) {
                System.out.printf("%5d", matriks[i][j]);
            }
            System.out.println();
        }
    }
}
    

