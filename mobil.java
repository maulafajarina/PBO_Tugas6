package tugas_praktikum6;

public class mobil {
    public static void main(String[] args) {
        String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};

        for (int i = 0; i < mobil.length; i++) {
            if (mobil[i].equals("Suzuki")) {
                mobil[i] = "Toyota";
                System.out.println("Indeks yang diubah: " + i);
                break;
            }
        }

        // Tampilkan hasil
        for (String m : mobil) {
            System.out.println(m);
        }
    }
}

    

