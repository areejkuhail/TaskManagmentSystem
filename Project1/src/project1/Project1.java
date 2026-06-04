/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package project1;

/**
 *
 * @author SAMSUNG
 */
public class Project1 {

    /**
     * @param args the command line arguments
     */

    public static void main(String[] args) {

 
        SystemConfig config = SystemConfig.getInstance();
        System.out.println("Max Students: " + config.getMaxStudents());

        
        LabFactory factory = new AILabFactory();
        LabSession MyLab = factory.createLab();
        MyLab.creatSession();

       
        ResourceRequest request = new ResourceRequest.Builder()
                .setStudentName("Areej")
                .setSoftware("SAMSUNG")
                .setDuration(5)
                .build();

        request.show();
    }
 }
