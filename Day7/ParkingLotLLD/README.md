# Parking Lot – Low-Level Design (Java)

A console-based, object-oriented parking lot implementation using core Java (no external dependencies).

## Features
- Multiple floors and parking spots
- Vehicle types: Motorcycle, Car, Truck
- Spot compatibility rules
- Automatic spot allocation (first available compatible spot)
- Ticket generation on entry
- Fee calculation on exit based on parked duration and vehicle type
- Availability display
- Clear separation of entities and services

## Run

Requires JDK 8 or later.

```bash
javac -d out src/main/java/parkinglot/*.java
java -cp out parkinglot.Main
```

## Main design
- `ParkingLot`: owns floors and coordinates parking/unparking.
- `ParkingFloor`: finds compatible free spots.
- `ParkingSpot`: represents an individual spot and its occupancy.
- `Vehicle`: base class for vehicle types.
- `ParkingTicket`: records entry time and spot assignment.
- `ParkingService`: handles parking, checkout, and fee calculation.
- `Main`: runnable demonstration.

## Core assumptions
- One vehicle occupies one spot.
- Motorcycle can use motorcycle, compact, or large spots.
- Car can use compact or large spots.
- Truck can use only large spots.
- Billing is rounded up to the next started hour.
- Rates are illustrative and can be changed in `ParkingService`.
