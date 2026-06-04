package singleton;

import java.util.HashMap;
import java.util.Map;

/**
 * Singleton Pattern
 * مدير إعدادات الفندق — نسخة واحدة مشتركة للكل
 */
public class HotelConfigManager {

    // النسخة الوحيدة — مشتركة بين كل الكلاسات
    private static HotelConfigManager instance;

    // إعدادات الفندق
    private final Map<String, String> settings;

    // private — ممنوع أي كلاس تعمل new مباشرة
    private HotelConfigManager() {
        settings = new HashMap<>();
        loadDefaults();
    }

    // الطريقة الوحيدة للوصول للنسخة
    public static HotelConfigManager getInstance() {
        if (instance == null) {
            instance = new HotelConfigManager(); // أول مرة بس
        }
        return instance; // نفس النسخة دايماً
    }

    // تحميل الإعدادات الافتراضية
    private void loadDefaults() {
        settings.put("hotel.name",        "Palm Hotel");
        settings.put("hotel.currency",    "USD");
        settings.put("hotel.checkInTime", "14:00");
        settings.put("hotel.checkOutTime","12:00");
        settings.put("hotel.taxRate",     "0.16");
        settings.put("hotel.maxGuests",   "500");
        System.out.println("[Config] Loaded: " + settings.get("hotel.name"));
    }

    // قراءة إعداد
    public String get(String key) {
        return settings.getOrDefault(key, "");
    }

    // تعديل إعداد
    public void set(String key, String value) {
        settings.put(key, value);
    }

    // نسبة الضريبة
    public double getTaxRate() {
        return Double.parseDouble(get("hotel.taxRate"));
    }

    // طباعة كل الإعدادات
    public void printAll() {
        System.out.println("=== Hotel Configuration ===");
        settings.forEach((k, v) -> System.out.println("  " + k + " = " + v));
    }
}