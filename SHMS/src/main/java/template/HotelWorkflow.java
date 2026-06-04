package template;

import builder.Booking;
import observer.NotificationManager;

/**
 * Template Method Pattern - Abstract Class
 * يحدد الترتيب الثابت لكل workflow
 * الأبناء يغيرون التفاصيل فقط
 */
public abstract class HotelWorkflow {

    protected final NotificationManager notificationManager;

    protected HotelWorkflow(NotificationManager notificationManager) {
        this.notificationManager = notificationManager;
    }

    // Template Method — final، الترتيب لا يتغير أبداً
    public final void execute(Booking booking) {
        System.out.println("\n══════════════════════════════════════");
        System.out.println("  " + getWorkflowName() + " | " + booking.getGuestName());
        System.out.println("══════════════════════════════════════");

        verifyGuestIdentity(booking);  // ثابت
        prepareRoom(booking);          // متغير
        performCoreStep(booking);      // متغير
        handleDocumentation(booking);  // ثابت
        sendNotification(booking);     // متغير

        System.out.println("  Done: " + getWorkflowName());
        System.out.println("══════════════════════════════════════\n");
    }

    // ── خطوات ثابتة — نفسها لكل workflow ──────────────

    protected void verifyGuestIdentity(Booking booking) {
        System.out.println("  [Step 1] Verifying: " + booking.getGuestId());
    }

    protected void handleDocumentation(Booking booking) {
        System.out.println("  [Step 4] Updating guest record.");
    }

    // ── خطوات متغيرة — الأبناء ينفذونها ───────────────

    protected abstract void prepareRoom(Booking booking);
    protected abstract void performCoreStep(Booking booking);
    protected abstract void sendNotification(Booking booking);
    protected abstract String getWorkflowName();
}