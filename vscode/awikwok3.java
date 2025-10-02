package vscode;
import java.io.*;
public class awikwok3{
    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Inputkan nama sekolah: ");
        String namaSekolah = input.readLine();
        
        System.out.print("Inputkan jarak rumah ke sekolah: ");
        Double Jarak = Double.parseDouble(input.readLine());
         
        System.out.print("inputkan plat no: ");
        char plat = input.readLine().charAt(:0);

        System.out.print("anak ke berapa: ");
        int anak = Integer.parseInt(input.readLine());

        System.out.println("=====OUTPUT=====");
        System.out.println("Nama sekolah: " + namaSekolah);
        System.out.println("jarak kesekolah " + Jarak);
        System.out.println("kode plat no: " + plat);
        System.out.println("anak ke: " + anak);


    }
}
