package factory;

/**
 * Factory Method Pattern - Concrete Product
 * الغرفة العادية: 80$/ليلة، سعة 2 أشخاص
 */
public class StandardRoom implements Room {

    private final int roomNumber;

    public StandardRoom(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    @Override public String getRoomType()      { return "Standard"; }
    @Override public double getPricePerNight() { return 80.0; }
    @Override public int    getCapacity()      { return 2; }
    @Override public int    getRoomNumber()    { return roomNumber; }

    @Override
    public String toString() {
        return String.format("[StandardRoom #%d | $%.2f/night | Cap: %d]",
                roomNumber, getPricePerNight(), getCapacity());
    }
}