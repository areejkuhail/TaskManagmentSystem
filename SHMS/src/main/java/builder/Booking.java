package builder;

import factory.Room;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Builder Pattern - Product
 * ورقة الحجز — تُبنى خطوة بخطوة عبر Builder
 * كل الحقول final — الكائن لا يتغير بعد البناء
 */
public class Booking {

    // ── الحقول المطلوبة ──────────────────────────────
    private final String    guestName;
    private final String    guestId;
    private final Room      room;
    private final LocalDate checkIn;
    private final LocalDate checkOut;

    // ── الحقول الاختيارية ────────────────────────────
    private final List<String> extraServices;
    private final String       mealPlan;
    private final boolean      airportPickup;
    private final String       specialRequests;

    // private — بس Builder يقدر ينشئ Booking
    private Booking(Builder b) {
        this.guestName       = b.guestName;
        this.guestId         = b.guestId;
        this.room            = b.room;
        this.checkIn         = b.checkIn;
        this.checkOut        = b.checkOut;
        this.extraServices   = b.extraServices;
        this.mealPlan        = b.mealPlan;
        this.airportPickup   = b.airportPickup;
        this.specialRequests = b.specialRequests;
    }

    // ── Getters ──────────────────────────────────────
    public String       getGuestName()      { return guestName; }
    public String       getGuestId()        { return guestId; }
    public Room         getRoom()           { return room; }
    public LocalDate    getCheckIn()        { return checkIn; }
    public LocalDate    getCheckOut()       { return checkOut; }
    public List<String> getExtraServices()  { return extraServices; }
    public String       getMealPlan()       { return mealPlan; }
    public boolean      hasAirportPickup()  { return airportPickup; }
    public String       getSpecialRequests(){ return specialRequests; }

    // حساب عدد الليالي
    public long getNights() {
        return checkIn.until(checkOut).getDays();
    }

    @Override
    public String toString() {
        return "\n╔══════════════════════════════════════╗\n"
             + "║         BOOKING CONFIRMATION         ║\n"
             + "╠══════════════════════════════════════╣\n"
             + "  Guest    : " + guestName + " (" + guestId + ")\n"
             + "  Room     : " + room.getRoomType() + " #" + room.getRoomNumber() + "\n"
             + "  Check-In : " + checkIn + "\n"
             + "  Check-Out: " + checkOut + "\n"
             + "  Nights   : " + getNights() + "\n"
             + "  Meal     : " + mealPlan + "\n"
             + "  Airport  : " + (airportPickup ? "Yes" : "No") + "\n"
             + "  Services : " + extraServices + "\n"
             + "  Requests : " + specialRequests + "\n"
             + "╚══════════════════════════════════════╝";
    }

    // ════════════════════════════════════════════════
    // Builder Pattern - Builder Class
    // يبني الحجز خطوة بخطوة
    // ════════════════════════════════════════════════
    public static class Builder {

        // مطلوبة — تُمرر بالـ constructor
        private final String    guestName;
        private final String    guestId;
        private final Room      room;
        private final LocalDate checkIn;
        private final LocalDate checkOut;

        // اختيارية — لها قيم افتراضية
        private List<String> extraServices  = new ArrayList<>();
        private String       mealPlan       = "None";
        private boolean      airportPickup  = false;
        private String       specialRequests = "None";

        // constructor يأخذ الحقول المطلوبة فقط
        public Builder(String guestName, String guestId, Room room,
                       LocalDate checkIn, LocalDate checkOut) {
            this.guestName = guestName;
            this.guestId   = guestId;
            this.room      = room;
            this.checkIn   = checkIn;
            this.checkOut  = checkOut;
        }

        // كل method ترجع this عشان نقدر نكتب سلسلة
        public Builder addService(String service) {
            this.extraServices.add(service);
            return this;
        }

        public Builder mealPlan(String plan) {
            this.mealPlan = plan;
            return this;
        }

        public Builder airportPickup(boolean pickup) {
            this.airportPickup = pickup;
            return this;
        }

        public Builder specialRequests(String requests) {
            this.specialRequests = requests;
            return this;
        }

        // بناء الكائن النهائي بعد التحقق
        public Booking build() {
            validate();
            System.out.println("[Builder] Booking created for: " + guestName);
            return new Booking(this);
        }

        // التحقق من البيانات قبل البناء
        private void validate() {
            if (guestName == null || guestName.isBlank())
                throw new IllegalStateException("Guest name is required");
            if (checkOut.isBefore(checkIn) || checkOut.isEqual(checkIn))
                throw new IllegalStateException("Check-out must be after check-in");
        }
    }
}