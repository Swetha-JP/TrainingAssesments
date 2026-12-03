package parkinglot;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ParkingService {
    private final ParkingLot parkingLot;
    private final Map<String, ParkingTicket> activeTickets = new HashMap<>();

    public ParkingService(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
    }

    public ParkingTicket parkVehicle(Vehicle vehicle) {
        if (activeTickets.containsKey(vehicle.getLicensePlate())) {
            throw new IllegalStateException("Vehicle is already parked");
        }

        ParkingSpot spot = parkingLot.findSpot(vehicle);
        if (spot == null) {
            throw new IllegalStateException("No compatible parking spot available");
        }

        spot.park(vehicle);
        ParkingTicket ticket = new ParkingTicket(
                UUID.randomUUID().toString(), vehicle, spot);
        activeTickets.put(vehicle.getLicensePlate(), ticket);
        return ticket;
    }

    public double unparkVehicle(String licensePlate) {
        String key = licensePlate.trim().toUpperCase();
        ParkingTicket ticket = activeTickets.remove(key);
        if (ticket == null) throw new IllegalArgumentException("No active ticket for vehicle");

        LocalDateTime exitTime = LocalDateTime.now();
        long minutes = Math.max(1, Duration.between(ticket.getEntryTime(), exitTime).toMinutes());
        long hours = (minutes + 59) / 60; // Round up each started hour.
        double fee = hours * hourlyRate(ticket.getVehicle().getType());

        ticket.getSpot().removeVehicle();
        ticket.close(exitTime, fee);
        return fee;
    }

    private double hourlyRate(VehicleType type) {
        switch (type) {
            case MOTORCYCLE: return 10.0;
            case CAR: return 20.0;
            case TRUCK: return 30.0;
            default: throw new IllegalArgumentException("Unknown vehicle type");
        }
    }

    public int getActiveTicketCount() { return activeTickets.size(); }
}
