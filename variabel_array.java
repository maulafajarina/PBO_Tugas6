package tugas_praktikum6;
 import java.util.Scanner;

public class variabel_array {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        //a. masukkan jumlah array
        System.out.print("Masukkan jumlah elemen array: ");
        int n = input.nextInt();

        int[] arr = new int[n];

        //b. isi elemen array
        for (int i = 0; i < n; i++) {
            System.out.print("Elemen ke-" + (i+1) + ": ");
            arr[i] = input.nextInt();
        }

        //c. nilai terbesar & terkecil
        int max = arr[0], min = arr[0];
        int maxIdx = 0, minIdx = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] > max) { max = arr[i]; maxIdx = i; }
            if (arr[i] < min) { min = arr[i]; minIdx = i; }
        }

        System.out.println("Nilai terbesar = " + max + " pada indeks " + maxIdx);
        System.out.println("Nilai terkecil = " + min + " pada indeks " + minIdx);

        //d. hitung rata-rata
        int sum = 0;
        for (int x : arr) sum += x;
        System.out.println("Rata-rata = " + (sum / (double)n));

        //e. jumlah elemen bernilai ganjil
        int ganjilCount = 0;
        for (int x : arr)
            if (x % 2 != 0) ganjilCount++;
        System.out.println("Jumlah elemen ganjil = " + ganjilCount);

        //f. jumlah elemen bernilai genap
        int genapCount = 0;
        for (int x : arr)
            if (x % 2 == 0) genapCount++;
        System.out.println("Jumlah elemen genap = " + genapCount);

        //g. check bilangan ganjil atau genap pada langkah ke-4
        System.out.println("Langkah ke-4 yaitu nilai = " + arr[3]);
        if (arr[3] % 2 == 0)
            System.out.println("Bilangan genap!");
        else
            System.out.println("Bilangan ganjil!");

        //h. urutkan array
        java.util.Arrays.sort(arr);
        System.out.println("Array setelah diurutkan:");
        for (int x : arr) System.out.print(x + " ");
    }
}

    

