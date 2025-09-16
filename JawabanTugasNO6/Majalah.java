/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul3PBO.JawabanTugasNO6;

/**
 *
 * @author YUDDZAYAS
 */
class Majalah extends ItemPerpustakaan {
    private String edisi;
    private int volume;
    
    public Majalah(String judul, int tahunTerbit, String edisi, int volume) {
        super(judul, tahunTerbit);
        this.edisi = edisi;
        this.volume = volume;
    }
    
    @Override
    public void displayInfo() {
        System.out.println("Jenis: Majalah");
        System.out.println("Judul: " + judul);
        System.out.println("Tahun Terbit: " + tahunTerbit);
        System.out.println("Edisi: " + edisi);
        System.out.println("Volume: " + volume);
        System.out.println("-----------------------------");
    }
} 
