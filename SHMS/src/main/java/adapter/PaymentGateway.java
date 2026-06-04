package adapter;

/**
 * Adapter Pattern - Target Interface
 * الواجهة الجديدة اللي النظام يتوقعها
 * بتستقبل: guestId و amount بالدولار
 */
public interface PaymentGateway {
    boolean processPayment(String guestId, double amount);
    String getPaymentStatus(String guestId);
}