/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import adapter.LegacyPaymentProcessor;
import adapter.PaymentAdapter;
import adapter.PaymentGateway;
import builder.Booking;
import factory.Room;
import factory.RoomFactory;
import factory.RoomFactoryProvider;
import observer.*;
import singleton.HotelConfigManager;
import strategy.*;
import template.CheckInWorkflow;
import template.CheckOutWorkflow;

import java.time.LocalDate;
/**
 *
 * @author SAMSUNG
 */
public class Main {

    public static void main(String[] args) {

       
    
 
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║     Smart Hospitality Management System (SHMS)       ║");
        System.out.println("╚══════════════════════════════════════════════════════╝\n");
 
        // -------------------------------------------------------
        // 1. SINGLETON — تحميل إعدادات الفندق
        // نسخة واحدة مشتركة للكل — لا تعارض بالبيانات
        // -------------------------------------------------------
        System.out.println("── [1] SINGLETON: تحميل إعدادات الفندق ──");
        HotelConfigManager config = HotelConfigManager.getInstance();
        config.printAll();
 
        // -------------------------------------------------------
        // 2. FACTORY METHOD — إنشاء الغرف
        // كل نوع غرفة عنده factory خاصة — بدون if/else
        // -------------------------------------------------------
        System.out.println("\n── [2] FACTORY METHOD: إنشاء الغرف ──");
        RoomFactory standardFactory = RoomFactoryProvider.getFactory("standard");
        RoomFactory deluxeFactory   = RoomFactoryProvider.getFactory("deluxe");
        RoomFactory suiteFactory    = RoomFactoryProvider.getFactory("suite");
 
        Room standardRoom = standardFactory.orderRoom(101);
        Room deluxeRoom   = deluxeFactory.orderRoom(205);
        Room suiteRoom    = suiteFactory.orderRoom(301);
 
        System.out.println("  " + standardRoom);
        System.out.println("  " + deluxeRoom);
        System.out.println("  " + suiteRoom);
 
        // -------------------------------------------------------
        // 3. BUILDER — بناء الحجز خطوة بخطوة
        // حقول مطلوبة + حقول اختيارية بدون constructor معقد
        // -------------------------------------------------------
        System.out.println("\n── [3] BUILDER: بناء الحجز ──");
        Booking booking = new Booking.Builder(
                    "Areej Kuhail",       // اسم النزيلة
                    "G-001",              // رقم الهوية
                    deluxeRoom,           // الغرفة المحجوزة
                    LocalDate.of(2025, 6, 10),  // تاريخ الدخول
                    LocalDate.of(2025, 6, 15)   // تاريخ الخروج
                )
                .mealPlan("Breakfast Only")     // خطة الوجبات
                .airportPickup(true)             // توصيل من المطار
                .addService("Gym Access")        // خدمة إضافية
                .addService("Extra Towels")      // خدمة إضافية
                .specialRequests("Quiet room")   // طلب خاص
                .build();
 
        System.out.println(booking);
 
        // -------------------------------------------------------
        // 4. OBSERVER — نظام الإشعارات
        // كل مشترك يتبلّغ تلقائياً — بدون ارتباط مباشر
        // -------------------------------------------------------
        System.out.println("\n── [4] OBSERVER: تسجيل المشتركين ──");
        NotificationManager notificationManager = new NotificationManager();
 
        // تسجيل المشتركين
        notificationManager.subscribe(new GuestObserver(booking.getGuestName()));
        notificationManager.subscribe(StaffObserverFactory.create("Front Desk"));
        notificationManager.subscribe(StaffObserverFactory.create("Housekeeping"));
        notificationManager.subscribe(ManagerObserverFactory.create());
 
        // إطلاق حدث تأكيد الحجز
        notificationManager.notifyAll(
            HotelEvent.BOOKING_CONFIRMED,
            "Booking confirmed for " + booking.getGuestName()
                + " | Room " + deluxeRoom.getRoomType() + " #" + deluxeRoom.getRoomNumber()
                + " | " + booking.getCheckIn() + " to " + booking.getCheckOut()
        );
 
        // -------------------------------------------------------
        // 5. TEMPLATE METHOD — workflow الدخول
        // ترتيب ثابت — الأبناء يغيرون التفاصيل فقط
        // -------------------------------------------------------
        System.out.println("\n── [5] TEMPLATE METHOD: Check-In ──");
        CheckInWorkflow checkIn = new CheckInWorkflow(notificationManager);
        checkIn.execute(booking);
 
        // -------------------------------------------------------
        // 6. STRATEGY — حساب الفاتورة ديناميكياً
        // نغير طريقة الحساب وقت التشغيل — بدون if/else
        // -------------------------------------------------------
        System.out.println("\n── [6] STRATEGY: حساب الفاتورة ──");
 
        // الطريقة العادية
        BillingContext billing = new BillingContext(new RegularPricingStrategy());
        double total = billing.executeStrategy(booking);
        System.out.printf("  الفاتورة (عادي): $%.2f%n", total);
 
        // تغيير الطريقة وقت التشغيل — خصم عضو
        billing.setStrategy(new MemberDiscountStrategy());
        double memberTotal = billing.executeStrategy(booking);
        System.out.printf("  الفاتورة (عضو): $%.2f%n", memberTotal);
 
        // -------------------------------------------------------
        // 7. ADAPTER — الدفع عبر النظام القديم
        // الـ Adapter يترجم بين النظام الجديد والقديم
        // -------------------------------------------------------
        System.out.println("\n── [7] ADAPTER: معالجة الدفع ──");
        LegacyPaymentProcessor legacy = new LegacyPaymentProcessor();
        PaymentGateway gateway = new PaymentAdapter(legacy);
 
        boolean success = gateway.processPayment(booking.getGuestId(), memberTotal);
        String  status  = gateway.getPaymentStatus(booking.getGuestId());
        System.out.println("  حالة الدفع: " + status);
 
        // إشعار بعد الدفع
        if (success) {
            notificationManager.notifyAll(
                HotelEvent.PAYMENT_PROCESSED,
                "Payment of $" + String.format("%.2f", memberTotal)
                    + " processed for " + booking.getGuestName()
            );
        }
 
        // -------------------------------------------------------
        // ترقية الغرفة
        // -------------------------------------------------------
        System.out.println("\n── ترقية الغرفة ──");
        Room upgradedRoom = suiteFactory.orderRoom(301);
        notificationManager.notifyAll(
            HotelEvent.ROOM_UPGRADED,
            booking.getGuestName() + " upgraded from " + deluxeRoom.getRoomType()
                + " to " + upgradedRoom.getRoomType() + " #" + upgradedRoom.getRoomNumber()
        );
 
        // -------------------------------------------------------
        // TEMPLATE METHOD — workflow الخروج
        // -------------------------------------------------------
        System.out.println("\n── [8] TEMPLATE METHOD: Check-Out ──");
        Booking checkoutBooking = new Booking.Builder(
                    booking.getGuestName(),
                    booking.getGuestId(),
                    upgradedRoom,
                    booking.getCheckIn(),
                    booking.getCheckOut()
                ).build();
 
        CheckOutWorkflow checkOut = new CheckOutWorkflow(notificationManager);
        checkOut.execute(checkoutBooking);
 
        // -------------------------------------------------------
        // STRATEGY — تجربة التسعير الموسمي
        // -------------------------------------------------------
        System.out.println("\n── STRATEGY: التسعير الموسمي ──");
        billing.setStrategy(new SeasonalPricingStrategy());
        double seasonalTotal = billing.executeStrategy(booking);
        System.out.printf("  الفاتورة (موسم): $%.2f%n", seasonalTotal);
 
        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println("║              SHMS Session Complete                  ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
    }
}
 