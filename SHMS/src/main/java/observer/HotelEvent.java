package observer;

/**
 * أنواع الأحداث بالفندق
 */
public enum HotelEvent {
    BOOKING_CONFIRMED,   // تأكيد الحجز
    CHECK_IN_COMPLETED,  // اكتمال الدخول
    PAYMENT_PROCESSED,   // معالجة الدفع
    CHECK_OUT_COMPLETED, // اكتمال الخروج
    ROOM_UPGRADED        // ترقية الغرفة
}