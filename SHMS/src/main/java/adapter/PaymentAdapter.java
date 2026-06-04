package adapter;

/**
 * Adapter Pattern - Adapter
 * المحوّل: يترجم بين النظام الجديد والقديم
 * 
 * الترجمة:
 * guestId  →  "GUEST-" + guestId
 * dollars  →  cents (× 100)
 * LEGACY_OK → PAYMENT_SUCCESS
 */
public class PaymentAdapter implements PaymentGateway {

    // النظام القديم
    private final LegacyPaymentProcessor oldSystem;

    public PaymentAdapter(LegacyPaymentProcessor oldSystem) {
        this.oldSystem = oldSystem;
    }

    @Override
    public boolean processPayment(String guestId, double amount) {
        System.out.println("  [Adapter] Translating new format to old format...");

        // ترجمة 1: guestId → clientCode
        String clientCode = "GUEST-" + guestId;

        // ترجمة 2: dollars → cents
        long amountInCents = Math.round(amount * 100);

        // نادي النظام القديم بعد الترجمة
        oldSystem.makePayment(clientCode, amountInCents);
        return true;
    }

    @Override
    public String getPaymentStatus(String guestId) {
        String oldResult = oldSystem.getLegacyStatus("GUEST-" + guestId);

        // ترجمة 3: LEGACY_OK → PAYMENT_SUCCESS
        return oldResult.startsWith("LEGACY_OK") ? "PAYMENT_SUCCESS" : "PAYMENT_FAILED";
    }
}