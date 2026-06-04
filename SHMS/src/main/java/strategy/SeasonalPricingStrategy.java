package strategy;

import builder.Booking;
import singleton.HotelConfigManager;

/**
 * Strategy Pattern - Concrete Strategy
 * التسعير الموسمي: زيادة 30% + ضريبة
 */
public class SeasonalPricingStrategy implements BillingStrategy {

    private static final double SURCHARGE = 0.30; // زيادة 30%

    @Override
    public double calculateTotal(Booking booking) {
        double base      = booking.getRoom().getPricePerNight() * booking.getNights();
        double surcharge = base * SURCHARGE;
        double after     = base + surcharge;
        double tax       = after * HotelConfigManager.getInstance().getTaxRate();
        double total     = after + tax;

        System.out.printf("  [Seasonal] Base: $%.2f | Surcharge: +$%.2f | Tax: $%.2f | Total: $%.2f%n",
                base, surcharge, tax, total);
        return total;
    }

    @Override
    public String getStrategyName() { return "Seasonal Pricing (30% surcharge)"; }
}