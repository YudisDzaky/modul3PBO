/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul3PBO.JawabanTugasNO6;

/**
 *
 * @author YUDDZAYAS
 */
abstract class ItemPerpustakaan {
    protected String judul;
    protected int tahunTerbit;
    
    public ItemPerpustakaan(String judul, int tahunTerbit) {
        this.judul = judul;
        this.tahunTerbit = tahunTerbit;
    }
    
    // Method abstrak untuk menampilkan informasi
    public abstract void displayInfo();
    
    // Getter
    public String getJudul() { return judul; }
    public int getTahunTerbit() { return tahunTerbit; }
}

