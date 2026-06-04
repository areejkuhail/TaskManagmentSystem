package strategy;

import builder.Booking;

/**
 * Strategy Pattern - Strategy Interface
 * كل طريقة حساب فاتورة لازم تنفذ هاي الـ interface
 */
public interface BillingStrategy {
    double calculateTotal(Booking booking); // احسب الفاتورة
    String getStrategyName();               // اسم الطريقة
}