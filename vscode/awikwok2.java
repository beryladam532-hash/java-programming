package vscode;

import java.util.Scanner;

public class awikwok2 {
    public static void main(String[] args) {
        Scanner input =new Scanner (System.in);

        System.out.print("Inputkan nama lengkap: ");
        String nama = input.nextLine();

        System.out.print("inputkan usia: ");
        int usia = input.nextInt();

        System.out.print("Inputkan kota asal: ");
        String kota = input.next();

        System.out.print("Inputkan tinggi: ");
        double tinggi = input.nextDouble();

        System.out.println("\n======= OUTPUT=======");
        System.out.println("nama lengkap = " + nama);
        System.out.println("usia = " + usia);
        System.out.println("kota asal = " + kota );
        System.out.println("tinggi = " + tinggi);


    }
}
