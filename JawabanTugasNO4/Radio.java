/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul3PBO.JawabanTugasNO4;

/**
 *
 * @author YUDDZAYAS
 */
class Radio implements AlatElektronik {
    @Override
    public void hidupkan() {
        System.out.println("Radio dinyalakan. Suara musik mengudara.");
    }
    
    @Override
    public void matikan() {
        System.out.println("Radio dimatikan. Suara terputus.");
    }
}