package factory;

/**
 * Factory Method Pattern - Concrete Product
 * غرفة الديلوكس: 150$/ليلة، سعة 3 أشخاص
 */
public class DeluxeRoom implements Room {

    private final int roomNumber;

    public DeluxeRoom(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    @Override public String getRoomType()      { return "Deluxe"; }
    @Override public double getPricePerNight() { return 150.0; }
    @Override public int    getCapacity()      { return 3; }
    @Override public int    getRoomNumber()    { return roomNumber; }

    @Override
    public String toString() {
        return String.format("[DeluxeRoom #%d | $%.2f/night | Cap: %d]",
                roomNumber, getPricePerNight(), getCapacity());
    }
}