/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul3PBO.JawabanTugasNO6;

/**
 *
 * @author YUDDZAYAS
 */
class Buku extends ItemPerpustakaan {
    private String pengarang;
    private int jumlahHalaman;
    
    public Buku(String judul, int tahunTerbit, String pengarang, int jumlahHalaman) {
             super(judul, tahunTerbit); 
        this.pengarang = pengarang;
        this.jumlahHalaman = jumlahHalaman;
    }
    
    @Override
    public void displayInfo() {
        System.out.println("Jenis: Buku");
        System.out.println("Judul: " + judul);
        System.out.println("Tahun Terbit: " + tahunTerbit);
        System.out.println("Pengarang: " + pengarang);
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
        System.out.println("-----------------------------");
    }
}