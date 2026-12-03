package parkinglot;

public class Main {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot("City Center Parking");

        ParkingFloor ground = new ParkingFloor(0);
        ground.addSpot(new ParkingSpot("G-M1", SpotType.MOTORCYCLE));
        ground.addSpot(new ParkingSpot("G-C1", SpotType.COMPACT));
        ground.addSpot(new ParkingSpot("G-L1", SpotType.LARGE));

        ParkingFloor first = new ParkingFloor(1);
        first.addSpot(new ParkingSpot("F1-C1", SpotType.COMPACT));
        first.addSpot(new ParkingSpot("F1-L1", SpotType.LARGE));

        lot.addFloor(ground);
        lot.addFloor(first);

        ParkingService service = new ParkingService(lot);

        System.out.println("Parking lot: " + lot.getName());
        System.out.println("Available spots: " + lot.getAvailableSpotCount());

        Vehicle car = new Car("TN 38 AB 1234");
        ParkingTicket ticket = service.parkVehicle(car);

        System.out.println("\nVehicle parked successfully");
        System.out.println("Ticket ID: " + ticket.getTicketId());
        System.out.println("Vehicle: " + ticket.getVehicle().getLicensePlate());
        System.out.println("Spot: " + ticket.getSpot().getSpotId());
        System.out.println("Entry time: " + ticket.getEntryTime());
        System.out.println("Available spots: " + lot.getAvailableSpotCount());

        double fee = service.unparkVehicle(car.getLicensePlate());
        System.out.println("\nVehicle checked out");
        System.out.println("Parking fee: Rs. " + fee);
        System.out.println("Available spots: " + lot.getAvailableSpotCount());
    }
}
