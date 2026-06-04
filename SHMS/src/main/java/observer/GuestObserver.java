package observer;

/**
 * Observer Pattern - Concrete Observer
 * يرسل إيميل للنزيل عند كل حدث
 */
public class GuestObserver implements HotelObserver {

    private final String guestName;

    public GuestObserver(String guestName) {
        this.guestName = guestName;
    }

    @Override
    public void update(HotelEvent event, String message) {
        System.out.println("  [Guest: " + guestName + "] Email: " + message);
    }
}

// ── باقي الـ Observers ─────────────────────────────────

/**
 * يرسل تنبيه للموظف
 */
class StaffObserver implements HotelObserver {

    private final String staffRole;

    public StaffObserver(String staffRole) {
        this.staffRole = staffRole;
    }

    @Override
    public void update(HotelEvent event, String message) {
        System.out.println("  [Staff: " + staffRole + "] Alert: " + message);
    }
}

/**
 * يحدث داشبورد المدير
 */
class ManagerObserver implements HotelObserver {

    @Override
    public void update(HotelEvent event, String message) {
        System.out.println("  [Manager] " + event + " | " + message);
    }
}