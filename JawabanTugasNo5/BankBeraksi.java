/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul3PBO.JawabanTugasNo5;

/**
 *
 * @author YUDDZAYAS
 */
public class BankBeraksi {
    public static void main(String[] args) {
        // Membuat berbagai jenis rekening
        Rekening tabungan = new RekeningTabungan("123456", 1000000);
        Rekening giro = new RekeningGiro("789012", 500000);
        Rekening deposito = new RekeningDeposito("345678", 2000000);
        
        // Demonstrasi setoran (sama untuk semua)
        System.out.println("=== SETORAN ===");
        tabungan.setor(200000);
        giro.setor(300000);
        deposito.setor(500000);
        
        System.out.println("\n=== PENARIKAN ===");
        // Demonstrasi penarikan (berbeda aturan)
        tabungan.tarik(300000);  // Tabungan - batas minimal
        giro.tarik(2000000);     // Giro - overdraft
        deposito.tarik(1000000); // Deposito - penalty
        
        System.out.println("\n=== SALDO AKHIR ===");
        System.out.println("Tabungan: Rp" + tabungan.getSaldo());
        System.out.println("Giro: Rp" + giro.getSaldo());
        System.out.println("Deposito: Rp" + deposito.getSaldo());
    }
}