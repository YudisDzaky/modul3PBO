/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul3PBO.Percobaan5Interface;

/**
 *
 * @author YUDDZAYAS
 */

public class HockeyDemo implements Hockey, Event {

    public void setHomeTeam(String name) {
        System.out.println("Home team: " + name);
    }

    public void setVisitingTeam(String name) {
        // Implementation
    }

    public void homeGoalScored() {
        // Implementation
    }

    public void visitingGoalScored() {
        // Implementation
    }

    public void endOfPeriod(int period) {
        // Implementation
    }

    public void overtimePeriod(int ot) {
        // Implementation
    }

    public void organize() {
        System.out.println("Match organized.");
    }

    public static void main(String[] args) {
        HockeyDemo hockeyDemo = new HockeyDemo();
        hockeyDemo.setHomeTeam("India");
        hockeyDemo.organize();
    }
}
