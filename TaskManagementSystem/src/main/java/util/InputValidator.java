/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class InputValidator {

    // الصيغة المطلوبة للتاريخ
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    // التحقق من أن العنوان غير فارغ
    public static boolean isTitleValid(String title) {
        return title != null && !title.trim().isEmpty();
    }

    // التحقق من أن الحالة إما open أو closed
    public static boolean isStatusValid(String status) {
        return status != null &&
                (status.trim().equalsIgnoreCase("open") ||
                 status.trim().equalsIgnoreCase("closed"));
    }

    // التحقق من أن حقل "أضافه" غير فارغ
    public static boolean isAddedByValid(String addedBy) {
        return addedBy != null && !addedBy.trim().isEmpty();
    }

    // التحقق من أن التاريخ بصيغة yyyy-MM-dd
    public static boolean isDateValid(String date) {
        if (date == null || date.trim().isEmpty()) return false;
        try {
            LocalDate.parse(date.trim(), FORMATTER);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    // تحويل النص إلى LocalDate
    public static LocalDate parseDate(String date) {
        return LocalDate.parse(date.trim(), FORMATTER);
    }

    // التحقق من جميع الحقول ويرجع رسالة الخطأ أو null إذا كل شي صح
    public static String validate(String title, String status, String addedBy, String date) {
        StringBuilder errors = new StringBuilder();
        if (!isTitleValid(title))     errors.append("• العنوان لا يجب أن يكون فارغاً\n");
        if (!isStatusValid(status))   errors.append("• الحالة يجب أن تكون open أو closed\n");
        if (!isAddedByValid(addedBy)) errors.append("• حقل 'أضافه' لا يجب أن يكون فارغاً\n");
        if (!isDateValid(date))       errors.append("• التاريخ يجب أن يكون بصيغة yyyy-MM-dd\n");
        return errors.length() == 0 ? null : errors.toString().trim();
    }
}
