/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project1;

/**
 *
 * @author SAMSUNG
 */
class SystemConfig {

    private static SystemConfig instance;
    private int maxStudents = 24;
     
    private SystemConfig() {}

    public static SystemConfig getInstance() {
        if (instance == null) {
            instance = new SystemConfig();
        }
        return instance;
    }

    public int getMaxStudents() {
        return maxStudents;
    }
}