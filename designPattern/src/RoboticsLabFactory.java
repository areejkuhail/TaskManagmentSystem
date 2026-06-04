/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author SAMSUNG
 */
class RoboticsLabFactory implements LabFactory {
    public LabSession createLab() {
        return new RoboticsLab();
    }
}