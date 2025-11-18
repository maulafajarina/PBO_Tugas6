package tugas_praktikum6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class data_campuran {
    public static void main(String[] args) {
        System.out.println("1. Menggunakan Array of Objects (Object[]):");
        Object[] dataCampuranArray = {19.0, 0.2, 'C', "java", true};
        
        for (Object data : dataCampuranArray) {
            System.out.println("   Nilai: " + data + ", Tipe: " + data.getClass().getSimpleName());
        }
        
        System.out.println("\n2. Menggunakan List<Object> (Lebih fleksibel):");
        //List<Object>
        List<Object> dataCampuranList = new ArrayList<>();
        dataCampuranList.add(19.0);
        dataCampuranList.add(0.2);
        dataCampuranList.add('C');
        dataCampuranList.add("java");
        dataCampuranList.add(true);

        System.out.println("   List Data: " + dataCampuranList);
    }
}
    

