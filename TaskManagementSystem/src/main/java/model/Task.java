/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;

public class Task {
    private int id;
    private String title;
    private String status; 
    private String added;
    private LocalDate creationDate;

    public Task(int id, String title, String status, String addedBy, LocalDate creationDate) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.added = addedBy;
        this.creationDate = creationDate;
    }

  
    public int getId() {
        return id; 
    }
    public void setId(int id) {
        this.id = id; 
    }
    public String getTitle() {
        return title; 
    }
    
    public void setTitle(String title) {
        this.title = title; 
    }
    public String getStatus() {
        return status; 
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getAddedBy() { 
        return added; 
    }
    public LocalDate getCreationDate() { 
        return creationDate;
    }
   
    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate; 
    }

    @Override
    public String toString() {
        return "[" + id + "] " + title + " | " + status + " | By: " + added + " | Date: " + creationDate;
    }
}