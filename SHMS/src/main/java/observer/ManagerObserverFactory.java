package observer;

/**
 * ينشئ ManagerObserver
 */
public class ManagerObserverFactory {
    public static HotelObserver create() {
        return new ManagerObserver();
    }
}