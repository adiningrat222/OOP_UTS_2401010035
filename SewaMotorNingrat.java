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

public class SewaMotorNingrat {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        SewaMotor sm = new SewaMotor();

        // input data
        sm.inputData();

        boolean telat = false;
        while (true) {
            System.out.print("Apakah telat pengembalian? (ya/tidak): ");
            String jawab = input.next();

            if (jawab.equalsIgnoreCase("ya")) {
                telat = true;
                break;
            } else if (jawab.equalsIgnoreCase("tidak")) {
                telat = false;
                break;
            } else {
                System.out.println("Input salah! Ketik 'ya' atau 'tidak'");
            }
        }

        sm.setTelat(telat);

        // tampilkan hasil
        sm.tampilkanData();
    }
}