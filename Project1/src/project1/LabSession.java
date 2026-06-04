/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project1;

/**
 *
 * @author SAMSUNG
 */
abstract class LabSession {
    protected String name;

    public LabSession(String name) {
        this.name = name;
    }

    public abstract void creatSession();
}
