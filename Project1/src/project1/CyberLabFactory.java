/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project1;

/**
 *
 * @author SAMSUNG
 */
class CyberLabFactory implements LabFactory {
    public LabSession createLab() {
        return new CyberSecurityLab();
    }
}
