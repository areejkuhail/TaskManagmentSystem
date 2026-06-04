package factory;

import java.util.HashMap;
import java.util.Map;

/**
 * يختار الـ Factory المناسبة بدون if/else
 * بيستخدم HashMap بدل الشروط
 */
public class RoomFactoryProvider {

    // قاموس: نوع الغرفة → factory خاصة فيها
    private static final Map<String, RoomFactory> FACTORIES = new HashMap<>();

    static {
        FACTORIES.put("standard", new StandardRoomFactory());
        FACTORIES.put("deluxe",   new DeluxeRoomFactory());
        FACTORIES.put("suite",    new SuiteRoomFactory());
    }

    // اجلب الـ factory المناسبة
    public static RoomFactory getFactory(String type) {
        RoomFactory factory = FACTORIES.get(type.toLowerCase());
        if (factory == null)
            throw new IllegalArgumentException("Unknown room type: " + type);
        return factory;
    }
}