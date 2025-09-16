/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul3PBO.JawabanTugasNO3;

/**
 *
 * @author YUDDZAYAS
 */
import java.util.Scanner;

// Kelas abstrak Kendaraan
abstract class Kendaraan {
    // Metode abstrak
    public abstract void nyalakanMesin();
    
    // Metode non-abstrak
    public void matikanMesin() {
        System.out.println("Mesin kendaraan dimatikan.");
    }
}

// Kelas turunan Mobil
class Mobil extends Kendaraan {
    @Override
    public void nyalakanMesin() {
        System.out.println("Mesin mobil dinyalakan dengan kunci kontak.");
    }
}

// Kelas turunan Motor
class Motor extends Kendaraan {
    @Override
    public void nyalakanMesin() {
        System.out.println("Mesin motor dinyalakan dengan kick starter.");
    }
}
