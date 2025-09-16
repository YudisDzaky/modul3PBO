/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul3PBO.JawabanTugasNO6;

/**
 *
 * @author YUDDZAYAS
 */
class DVD extends ItemPerpustakaan {
    private int durasi; // dalam menit
    private String genre;
    
    public DVD(String judul, int tahunTerbit, int durasi, String genre) {
        super(judul, tahunTerbit);
        this.durasi = durasi;
        this.genre = genre;
    }
    
    @Override
    public void displayInfo() {
        System.out.println("Jenis: DVD");
        System.out.println("Judul: " + judul);
        System.out.println("Tahun Terbit: " + tahunTerbit);
        System.out.println("Durasi: " + durasi + " menit");
        System.out.println("Genre: " + genre);
        System.out.println("-----------------------------");
    }
}
