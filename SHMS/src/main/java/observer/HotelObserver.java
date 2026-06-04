package observer;

/**
 * Observer Pattern - Observer Interface
 * كل مشترك لازم ينفذ هاي الـ interface
 */
public interface HotelObserver {
    void update(HotelEvent event, String message);
}