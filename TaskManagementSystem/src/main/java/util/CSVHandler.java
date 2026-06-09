/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import model.Task;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CSVHandler {

    private static final String FILE_PATH = "tasks.csv";

    // Load tasks from CSV file
    public static List<Task> loadTasks() {
        List<Task> tasks = new ArrayList<>();

        File file = new File(FILE_PATH);
        if (!file.exists()) {
            createSampleCSV();
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            boolean firstLine = true;
            while ((line = br.readLine()) != null) {
                if (firstLine) { firstLine = false; continue; } 
                String[] parts = line.split(",");
                if (parts.length < 5) continue;

                int id = Integer.parseInt(parts[0].trim());
                String title = parts[1].trim();
                String status = parts[2].trim();
                String addedBy = parts[3].trim();
                LocalDate date = LocalDate.parse(parts[4].trim());

                tasks.add(new Task(id, title, status, addedBy, date));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return tasks;
    }

   
    public static void saveTask(Task task) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            bw.newLine();
            bw.write(task.getId() + "," + task.getTitle() + "," +
                     task.getStatus() + "," + task.getAddedBy() + "," +
                     task.getCreationDate());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Create a sample CSV file with initial data
    private static void createSampleCSV() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            bw.write("id,title,status,addedBy,creationDate");
            bw.newLine(); bw.write("1,Fix login bug,open,Ali,2024-01-10");
            bw.newLine(); bw.write("2,Design homepage,closed,Sami,2024-01-12");
            bw.newLine(); bw.write("3,Add reports,open,Ali,2024-01-15");
            bw.newLine(); bw.write("4,Testing module,closed,Nour,2024-01-18");
            bw.newLine(); bw.write("5,Update docs,open,Sami,2024-01-20");
            bw.newLine(); bw.write("6,Analyze data,open,Ali,2024-01-22");
            bw.newLine(); bw.write("7,Archive old,closed,Sami,2024-02-01");
            bw.newLine(); bw.write("8,Review code,open,Nour,2024-02-05");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}