/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sewamotorningrat;

/**
 *
 * @author Ningrat
 * 20/04/2026
 */
import java.util.Scanner;

class SewaMotor {

    private String namaPenyewa;
    private String jenisMotor;
    private int lamaSewa;
    private double hargaPerHari;
    private boolean telat;

    public void inputData() {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama penyewa: ");
        namaPenyewa = input.nextLine();

        System.out.print("Masukkan jenis motor: ");
        jenisMotor = input.nextLine();

        System.out.print("Masukkan lama sewa (hari): ");
        lamaSewa = input.nextInt();

        System.out.print("Masukkan harga per hari: ");
        hargaPerHari = input.nextDouble();
    }

    public void setTelat(boolean telat) {
        this.telat = telat;
    }

    public double hitungTotal() {
        double total = lamaSewa * hargaPerHari;

        if (telat) {
            total = total * 1.2; // denda 20%
        }

        return total;
    }

    public void tampilkanData() {
        System.out.println("\n===== DATA SEWA MOTOR =====");
        System.out.println("Nama Penyewa : " + namaPenyewa);
        System.out.println("Jenis Motor  : " + jenisMotor);
        System.out.println("Lama Sewa    : " + lamaSewa + " hari");
        System.out.println("Harga/Hari   : " + hargaPerHari);
        System.out.println("Telat        : " + (telat ? "Ya" : "Tidak"));
        System.out.println("Total Bayar  : " + hitungTotal());
    }
}