package parkinglot;

public class ParkingSpot {
    private final String spotId;
    private final SpotType type;
    private Vehicle parkedVehicle;

    public ParkingSpot(String spotId, SpotType type) {
        this.spotId = spotId;
        this.type = type;
    }

    public boolean isAvailable() { return parkedVehicle == null; }

    public boolean canFit(Vehicle vehicle) {
        return isAvailable() && vehicle.canFitIn(type);
    }

    public void park(Vehicle vehicle) {
        if (!canFit(vehicle)) {
            throw new IllegalStateException("Spot " + spotId + " cannot fit this vehicle");
        }
        parkedVehicle = vehicle;
    }

    public void removeVehicle() {
        if (isAvailable()) {
            throw new IllegalStateException("Spot is already empty");
        }
        parkedVehicle = null;
    }

    public String getSpotId() { return spotId; }
    public SpotType getType() { return type; }
    public Vehicle getParkedVehicle() { return parkedVehicle; }
}
