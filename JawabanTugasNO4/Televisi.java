/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul3PBO.JawabanTugasNO4;

/**
 *
 * @author YUDDZAYAS
 */
class Televisi implements AlatElektronik {
    @Override
    public void hidupkan() {
        System.out.println("Televisi dinyalakan. Layar menyala.");
    }
    
    @Override
    public void matikan() {
        System.out.println("Televisi dimatikan. Layar gelap.");
    }
}