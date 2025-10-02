package vscode;

import javax.swing.JOptionPane;

public class SeleksiSiswa {
    public static void main(String[] args) {
        // Input nilai rapor
        String nilaiInput = JOptionPane.showInputDialog("Masukkan nilai rapor:");
        int nilai = Integer.parseInt(nilaiInput);

        // Input umur
        String umurInput = JOptionPane.showInputDialog("Masukkan umur:");
        int umur = Integer.parseInt(umurInput);

        // Proses seleksi
        boolean lulus = (nilai >= 78) && (umur >= 15);

        // Tampilkan hasil
        JOptionPane.showMessageDialog(null, "Hasil seleksi: " + lulus);
    }
}
