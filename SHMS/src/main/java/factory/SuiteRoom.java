package factory;

/**
 * Factory Method Pattern - Concrete Product
 * الجناح: 350$/ليلة، سعة 6 أشخاص
 */
public class SuiteRoom implements Room {

    private final int roomNumber;

    public SuiteRoom(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    @Override public String getRoomType()      { return "Suite"; }
    @Override public double getPricePerNight() { return 350.0; }
    @Override public int    getCapacity()      { return 6; }
    @Override public int    getRoomNumber()    { return roomNumber; }

    @Override
    public String toString() {
        return String.format("[SuiteRoom #%d | $%.2f/night | Cap: %d]",
                roomNumber, getPricePerNight(), getCapacity());
    }
}