/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import model.Task;
import java.util.*;
import java.util.stream.Collectors;

public class TaskAnalyzer {

    // المتطلب 6: عرض عناوين المهام حسب المستخدم مرتبة بالـ ID
    public static List<String> getTasksByUser(List<Task> tasks, String userName) {
        return tasks.stream()
                .filter(t -> t.getAddedBy().equalsIgnoreCase(userName))
                .sorted(Comparator.comparingInt(Task::getId))
                .map(Task::getTitle)
                .collect(Collectors.toList());
    }

    // المتطلب 7: عرض أقدم 4 مهام حسب تاريخ الإنشاء
    public static List<Task> getEarliestFourTasks(List<Task> tasks) {
        return tasks.stream()
                .sorted(Comparator.comparing(Task::getCreationDate))
                .limit(4)
                .collect(Collectors.toList());
    }

    // المتطلب 8: المهام التي تبدأ بحرف A وطولها 7 أحرف بالضبط
    public static List<Task> getTasksStartingWithAAndLength7(List<Task> tasks) {
        return tasks.stream()
                .filter(t -> t.getTitle().length() == 7
                        && t.getTitle().toLowerCase().startsWith("a"))
                .collect(Collectors.toList());
    }

    // المتطلب 9: إيجاد المستخدم الأكثر إضافة للمهام
    public static String getMostActiveContributor(List<Task> tasks) {
        return tasks.stream()
                .collect(Collectors.groupingBy(Task::getAddedBy, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("لا توجد مهام");
    }

    // المتطلب 10: حساب عدد المهام المفتوحة
    public static long countOpenTasks(List<Task> tasks) {
        return tasks.stream()
                .filter(t -> t.getStatus().equalsIgnoreCase("open"))
                .count();
    }

    // المتطلب 10: حساب عدد المهام المغلقة
    public static long countClosedTasks(List<Task> tasks) {
        return tasks.stream()
                .filter(t -> t.getStatus().equalsIgnoreCase("closed"))
                .count();
    }

    // المتطلب 11: حساب عدد المهام التي أضافها مستخدم معين
    public static long countTasksByUser(List<Task> tasks, String userName) {
        return tasks.stream()
                .filter(t -> t.getAddedBy().equalsIgnoreCase(userName))
                .count();
    }
}
