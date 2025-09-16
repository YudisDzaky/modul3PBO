/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul3PBO.JawabanTugasNO6;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author YUDDZAYAS
 */

public class SistemPerpustakaan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<ItemPerpustakaan> items = new ArrayList<>();
        
        while (true) {
            System.out.println("\n=== SISTEM PERPUSTAKAAN ===");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Tambah Majalah");
            System.out.println("3. Tambah DVD");
            System.out.println("4. Tampilkan Semua Item");
            System.out.println("5. Keluar");
            System.out.print("Pilihan: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    System.out.print("Judul Buku: ");
                    String judulBuku = scanner.nextLine();
                    System.out.print("Tahun Terbit: ");
                    int tahunBuku = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Pengarang: ");
                    String pengarang = scanner.nextLine();
                    System.out.print("Jumlah Halaman: ");
                    int halaman = scanner.nextInt();
                    items.add(new Buku(judulBuku, tahunBuku, pengarang, halaman));
                    break;
                    
                case 2:
                    System.out.print("Judul Majalah: ");
                    String judulMajalah = scanner.nextLine();
                    System.out.print("Tahun Terbit: ");
                    int tahunMajalah = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Edisi: ");
                    String edisi = scanner.nextLine();
                    System.out.print("Volume: ");
                    int volume = scanner.nextInt();
                    items.add(new Majalah(judulMajalah, tahunMajalah, edisi, volume));
                    break;
                    
                case 3:
                    System.out.print("Judul DVD: ");
                    String judulDVD = scanner.nextLine();
                    System.out.print("Tahun Terbit: ");
                    int tahunDVD = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Durasi (menit): ");
                    int durasi = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Genre: ");
                    String genre = scanner.nextLine();
                    items.add(new DVD(judulDVD, tahunDVD, durasi, genre));
                    break;
                    
                case 4:
                    System.out.println("\n=== DAFTAR ITEM PERPUSTAKAAN ===");
                    if (items.isEmpty()) {
                        System.out.println("Tidak ada item dalam perpustakaan.");
                    } else {
                        for (ItemPerpustakaan item : items) {
                            item.displayInfo();
                        }
                    }
                    break;
                    
                case 5:
                    System.out.println("Terima kasih!");
                    scanner.close();
                    return;
                    
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }
}