package perulanganlanjutan;
import java.util.Scanner;
public class tugas12cara2 {
     public static void main(String[] args) {
        
            Scanner input = new Scanner(System.in);
    
            System.out.print("Input: ");
            int n = input.nextInt();
    
            System.out.println("Output (Cara 2):");
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= n; j++) {
                    if (i == 1 || i == n || j == 1 || j == n || i == j || i + j == n + 1) {
                        System.out.print("* ");
                    } else {
                        System.out.print("  ");
                    }
                }
                System.out.println();
            }
        }
}
