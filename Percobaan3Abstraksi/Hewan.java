/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul3PBO.Percobaan3Abstraksi;

/**
 *
 * @author YUDDZAYAS
 */
import java.util.Scanner;

// Kelas abstract Hewan
abstract class Hewan {
    public abstract void suara();
    
    public void tidur() {
        System.out.println("Hewan sedang tidur");
    }
}

// Kelas turunan Anjing
class Anjing extends Hewan {
    @Override
    public void suara() {
        System.out.println("Anjing menggonggong");
    }
}

// Kelas turunan Kucing
class Kucing extends Hewan {
    @Override
    public void suara() {
        System.out.println("Kucing mengeong");
    }
}
