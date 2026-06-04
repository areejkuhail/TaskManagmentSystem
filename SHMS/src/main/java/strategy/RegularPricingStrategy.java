package strategy;

import builder.Booking;
import singleton.HotelConfigManager;

/**
 * Strategy Pattern - Concrete Strategy
 * التسعير العادي: السعر الأساسي + ضريبة 16%
 */
public class RegularPricingStrategy implements BillingStrategy {

    @Override
    public double calculateTotal(Booking booking) {
        double base  = booking.getRoom().getPricePerNight() * booking.getNights();
        double tax   = base * HotelConfigManager.getInstance().getTaxRate();
        double total = base + tax;

        System.out.printf("  [Regular] Base: $%.2f | Tax: $%.2f | Total: $%.2f%n",
                base, tax, total);
        return total;
    }

    @Override
    public String getStrategyName() { return "Regular Pricing"; }
}