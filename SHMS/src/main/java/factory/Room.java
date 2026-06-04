package factory;

/**
 * Factory Method Pattern - Product Interface
 * الواجهة المشتركة لكل أنواع الغرف
 */
public interface Room {
    String getRoomType();       // نوع الغرفة
    double getPricePerNight();  // السعر لليلة
    int    getCapacity();       // عدد الأشخاص
    int    getRoomNumber();     // رقم الغرفة
}