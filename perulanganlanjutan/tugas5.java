package perulanganlanjutan;

public class tugas5 {
       public static void main(String[] args) {
            for (int i = 1; i <= 20; i++) {
                if (i >= 6 && i <= 15) {
                    continue; // skip angka 6 sampai 15
                }
                System.out.print(i + "\t");
            }
        }
}
