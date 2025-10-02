package perulangan;
import java.util.Scanner;
public class perulangan13 {
    public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
    
            int deret = 1;
            int deretsebelumnya = 1;
            int jumlah = 0;
    
            System.out.print("Jumlah deret: ");
            int jumlahderet = input.nextInt();
    
            int i = 1;
            do {
                System.out.print(deret + " ");
                jumlah = deretsebelumnya + deret;
                deretsebelumnya = deret;
                deret = jumlah;
                i++;
            } while (i <= jumlahderet);
        }
}
