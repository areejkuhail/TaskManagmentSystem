package template;

import builder.Booking;
import observer.HotelEvent;
import observer.NotificationManager;

/**
 * Template Method Pattern - Concrete Class
 * workflow الخروج — تنفذ الخطوات المتغيرة
 */
public class CheckOutWorkflow extends HotelWorkflow {

    public CheckOutWorkflow(NotificationManager notificationManager) {
        super(notificationManager);
    }

    @Override
    protected void prepareRoom(Booking booking) {
        System.out.println("  [Step 2] Housekeeping scheduled for room #"
                + booking.getRoom().getRoomNumber());
    }

    @Override
    protected void performCoreStep(Booking booking) {
        System.out.println("  [Step 3] Key card deactivated.");
        System.out.println("           " + booking.getGuestName() + " is departing.");
    }

    @Override
    protected void sendNotification(Booking booking) {
        String msg = "Thank you " + booking.getGuestName()
                + "! We hope to see you again.";
        notificationManager.notifyAll(HotelEvent.CHECK_OUT_COMPLETED, msg);
    }

    @Override
    protected String getWorkflowName() { return "Check-Out Workflow"; }
}