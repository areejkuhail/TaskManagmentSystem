package template;

import builder.Booking;
import observer.HotelEvent;
import observer.NotificationManager;

/**
 * Template Method Pattern - Concrete Class
 * workflow الدخول — تنفذ الخطوات المتغيرة
 */
public class CheckInWorkflow extends HotelWorkflow {

    public CheckInWorkflow(NotificationManager notificationManager) {
        super(notificationManager);
    }

    @Override
    protected void prepareRoom(Booking booking) {
        System.out.println("  [Step 2] Room #" + booking.getRoom().getRoomNumber()
                + " is clean and ready.");
    }

    @Override
    protected void performCoreStep(Booking booking) {
        System.out.println("  [Step 3] Key card issued for room #"
                + booking.getRoom().getRoomNumber());
    }

    @Override
    protected void sendNotification(Booking booking) {
        String msg = "Welcome " + booking.getGuestName()
                + "! Room #" + booking.getRoom().getRoomNumber()
                + " | Check-out: " + booking.getCheckOut();
        notificationManager.notifyAll(HotelEvent.CHECK_IN_COMPLETED, msg);
    }

    @Override
    protected String getWorkflowName() { return "Check-In Workflow"; }
}