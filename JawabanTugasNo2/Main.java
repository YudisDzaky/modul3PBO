/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul3PBO.JawabanTugasNo2;

import java.util.Scanner;

/**
 *
 * @author YUDDZAYAS
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Hewan[] hewanArray = new Hewan[4];
        hewanArray[0] = new Anjing();
        hewanArray[1] = new Kucing();
        hewanArray[2] = new Kucing();
        hewanArray[3] = new Burung(); // Tambahan objek Burung

         System.out.println("Pilih hewan dari 0 hingga 3:");


        int pilihan = scanner.nextInt();

        if (pilihan >= 0 && pilihan < hewanArray.length) {
            hewanArray[pilihan].suara();
        } else {
            System.out.println("Pilihan tidak valid.");
        }
        scanner.close();
    }
}
