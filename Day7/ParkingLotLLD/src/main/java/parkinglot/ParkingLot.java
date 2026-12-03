package parkinglot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ParkingLot {
    private final String name;
    private final List<ParkingFloor> floors = new ArrayList<>();

    public ParkingLot(String name) {
        this.name = name;
    }

    public void addFloor(ParkingFloor floor) { floors.add(floor); }

    public ParkingSpot findSpot(Vehicle vehicle) {
        for (ParkingFloor floor : floors) {
            ParkingSpot spot = floor.findAvailableSpot(vehicle);
            if (spot != null) return spot;
        }
        return null;
    }

    public int getAvailableSpotCount() {
        int total = 0;
        for (ParkingFloor floor : floors) total += floor.getAvailableSpotCount();
        return total;
    }

    public String getName() { return name; }
    public List<ParkingFloor> getFloors() {
        return Collections.unmodifiableList(floors);
    }
}
