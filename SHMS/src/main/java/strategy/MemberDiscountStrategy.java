package strategy;

import builder.Booking;
import singleton.HotelConfigManager;

/**
 * Strategy Pattern - Concrete Strategy
 * تسعير العضو: خصم 20% + ضريبة
 */
public class MemberDiscountStrategy implements BillingStrategy {

    private static final double DISCOUNT = 0.20; // خصم 20%

    @Override
    public double calculateTotal(Booking booking) {
        double base     = booking.getRoom().getPricePerNight() * booking.getNights();
        double discount = base * DISCOUNT;
        double after    = base - discount;
        double tax      = after * HotelConfigManager.getInstance().getTaxRate();
        double total    = after + tax;

        System.out.printf("  [Member] Base: $%.2f | Discount: -$%.2f | Tax: $%.2f | Total: $%.2f%n",
                base, discount, tax, total);
        return total;
    }

    @Override
    public String getStrategyName() { return "Member Discount (20% off)"; }
}