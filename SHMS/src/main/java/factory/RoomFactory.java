package factory;

/**
 * Factory Method Pattern - Abstract Creator
 * الأب: يحدد Factory Method
 * كل subclass تقرر أي نوع غرفة تنشئ
 */
public abstract class RoomFactory {

    // Factory Method — كل subclass تنفذها
    public abstract Room createRoom(int roomNumber);

    // ينشئ الغرفة ويطبع رسالة
    public Room orderRoom(int roomNumber) {
        Room room = createRoom(roomNumber);
        System.out.println("[Factory] Created " + room.getRoomType()
                + " room #" + roomNumber
                + " | $" + room.getPricePerNight() + "/night");
        return room;
    }
}

// ── Concrete Factories ─────────────────────────────────

// مصنع الغرفة العادية
class StandardRoomFactory extends RoomFactory {
    @Override
    public Room createRoom(int roomNumber) {
        return new StandardRoom(roomNumber);
    }
}

// مصنع غرفة الديلوكس
class DeluxeRoomFactory extends RoomFactory {
    @Override
    public Room createRoom(int roomNumber) {
        return new DeluxeRoom(roomNumber);
    }
}

// مصنع الجناح
class SuiteRoomFactory extends RoomFactory {
    @Override
    public Room createRoom(int roomNumber) {
        return new SuiteRoom(roomNumber);
    }
}