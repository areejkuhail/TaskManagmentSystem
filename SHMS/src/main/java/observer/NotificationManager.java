package observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Observer Pattern - Subject
 * يحتفظ بقائمة المشتركين ويبلّغهم عند كل حدث
 */
public class NotificationManager {

    // قائمة المشتركين
    private final List<HotelObserver> observers = new ArrayList<>();

    // اشتراك
    public void subscribe(HotelObserver observer) {
        observers.add(observer);
    }

    // إلغاء اشتراك
    public void unsubscribe(HotelObserver observer) {
        observers.remove(observer);
    }

    // إبلاغ الكل تلقائياً
    public void notifyAll(HotelEvent event, String message) {
        System.out.println("\n[NotificationManager] Event: " + event);
        for (HotelObserver o : observers) {
            o.update(event, message);
        }
    }
}