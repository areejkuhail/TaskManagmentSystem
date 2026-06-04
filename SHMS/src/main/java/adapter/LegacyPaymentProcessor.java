package adapter;

/**
 * Adapter Pattern - Adaptee
 * النظام القديم للدفع - لا نقدر نعدله
 * بيستقبل: clientCode و amountInCents
 */
public class LegacyPaymentProcessor {

    // دفع بالنظام القديم
    public void makePayment(String clientCode, long amountInCents) {
        System.out.println("  [OldSystem] Client: " + clientCode
                + " | Amount: $" + String.format("%.2f", amountInCents / 100.0));
        System.out.println("  [OldSystem] Payment approved.");
    }

    // حالة الدفع بالنظام القديم
    public String getLegacyStatus(String clientCode) {
        return "LEGACY_OK:" + clientCode;
    }
}