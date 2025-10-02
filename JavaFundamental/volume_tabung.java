import java.util.Scanner;

public class volume_tabung {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        System.out.print("inputkan jari-jari : ");
        int r = input.nextInt();

        System.out.print("inputkan tinggi :");
        int t = input.nextInt();

        double Volume = Math.PI * r * r * t;

        System.out.print("volume tabung = " + Volume );

    }
}
