package observer;

/**
 * ينشئ StaffObserver
 */
public class StaffObserverFactory {
    public static HotelObserver create(String role) {
        return new StaffObserver(role);
    }
}