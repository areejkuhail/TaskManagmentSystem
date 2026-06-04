/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Task;
import util.CSVHandler;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class MainController {

    private ObservableList<Task> taskList;
    private int nextId;

    public MainController() {
        List<Task> loaded = CSVHandler.loadTasks();
        taskList = FXCollections.observableArrayList(loaded);
        nextId = loaded.stream().mapToInt(Task::getId).max().orElse(0) + 1;
    }

    public ObservableList<Task> getTaskList() {
        return taskList;
    }

  
    public String addTask(String title, String status, String addedBy, String dateStr) {
        if (title == null || title.trim().isEmpty())
            return "Error: Title must not be empty.";

        status = status.trim().toLowerCase();
        if (!status.equals("open") && !status.equals("closed"))
            return "Error: Status must be 'open' or 'closed'.";

        if (addedBy == null || addedBy.trim().isEmpty())
            return "Error: 'Added By' must not be empty.";

        LocalDate date;
        try {
            date = LocalDate.parse(dateStr.trim());
        } catch (Exception e) {
            return "Error: Date must be in format YYYY-MM-DD.";
        }

        Task task = new Task(nextId++, title.trim(), status, addedBy.trim(), date);
        taskList.add(task);
        CSVHandler.saveTask(task);
        return "Success";
    }

    
    public int getTotalCount() {
        return taskList.size();
    }


    public List<String> getTasksByUser(String username) {
        return taskList.stream()
                .filter(t -> t.getAddedBy().equalsIgnoreCase(username))
                .sorted(Comparator.comparingInt(Task::getId))
                .map(Task::getTitle)
                .collect(Collectors.toList());
    }

   
    public List<Task> getEarliestFourTasks() {
        return taskList.stream()
                .sorted(Comparator.comparing(Task::getCreationDate))
                .limit(4)
                .collect(Collectors.toList());
    }

   
    public List<String> getTasksStartingWithA() {
        return taskList.stream()
                .map(Task::getTitle)
                .filter(t -> t.length() == 7 && t.toLowerCase().startsWith("a"))
                .collect(Collectors.toList());
    }

    
    public String getMostActiveUser() {
        return taskList.stream()
                .collect(Collectors.groupingBy(Task::getAddedBy, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(e -> e.getKey() + " (" + e.getValue() + " tasks)")
                .orElse("No tasks found.");
    }

  
    public Map<String, Long> getStatusCount() {
        Map<String, Long> map = new LinkedHashMap<>();
        map.put("open", taskList.stream().filter(t -> t.getStatus().equals("open")).count());
        map.put("closed", taskList.stream().filter(t -> t.getStatus().equals("closed")).count());
        return map;
    }

    
    public long countTasksByUser(String username) {
        return taskList.stream()
                .filter(t -> t.getAddedBy().equalsIgnoreCase(username))
                .count();
    }
}
