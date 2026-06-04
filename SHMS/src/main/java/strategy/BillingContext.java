package strategy;

import builder.Booking;

/**
 * Strategy Pattern - Context
 * يحتفظ بطريقة الحساب الحالية
 * يقدر يغيرها وقت التشغيل بدون ما يتعدل
 */
public class BillingContext {

    // طريقة الحساب الحالية
    private BillingStrategy strategy;

    public BillingContext(BillingStrategy strategy) {
        this.strategy = strategy;
    }

    // تغيير الطريقة وقت التشغيل
    public void setStrategy(BillingStrategy strategy) {
        System.out.println("[Billing] Strategy changed to: " + strategy.getStrategyName());
        this.strategy = strategy;
    }

    // تنفيذ الحساب بالطريقة الحالية
    public double executeStrategy(Booking booking) {
        System.out.println("[Billing] Applying: " + strategy.getStrategyName());
        return strategy.calculateTotal(booking);
    }
}