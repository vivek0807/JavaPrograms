package LLD;

import java.util.*;

/**
 * PARKING lot
 */
enum VehicleSize{
    SMALL,
    MEDIUM,
    LARGE
}
abstract  class Vehicle{
    String numberPlate;
    VehicleSize vehicleSize;

    public Vehicle(String numberPlate, VehicleSize vehicleSize) {
        this.numberPlate = numberPlate;
        this.vehicleSize = vehicleSize;
    }
}

class ParkingSpot{

    String parkingSpotId;

    VehicleSize size;

    private Vehicle parkedVehicle;

    public ParkingSpot(String parkingSpotId, VehicleSize size, Vehicle vehicle) {
        this.parkingSpotId = parkingSpotId;
        this.size = size;
        this.parkedVehicle = vehicle;
    }

    boolean isAvailable(){
        return this.parkedVehicle==null;
    }

    boolean canFitVehicle(Vehicle vehicle){

        return this.size.ordinal()<=vehicle.vehicleSize.ordinal();
    }

    public  synchronized void   parkVehicle(Vehicle vehicle){
        if ( isAvailable() & canFitVehicle( vehicle)){
            this.parkedVehicle=vehicle;
        }
    }

    public synchronized void unParkVehicle(){
        this.parkedVehicle=null;
    }
}

class ParkingFloor{
    int floorNumber;
    List<ParkingSpot> parkingSpots;

    public ParkingFloor(int floorNumber, Map<VehicleSize,Integer> spotNumbers) {
        this.floorNumber = floorNumber;
        this.parkingSpots = parkingSpots;
    }

    void initializeSpots(Map<VehicleSize,Integer> spotNumbers){

        for(VehicleSize vehicleSize: spotNumbers.keySet()){

            for (int i = 0; i < spotNumbers.get(vehicleSize) ; i++) {
                if (parkingSpots ==null){
                    parkingSpots = new ArrayList<>();
                }
                parkingSpots.add(new ParkingSpot(UUID.randomUUID().toString(),vehicleSize,null));
            }
        }
    }
}

interface SpotAllocationStrategy{
    ParkingSpot findSpot(VehicleSize size);
}

class BestFitStrategy implements SpotAllocationStrategy{

    ParkingFloor parkingFloor;
    @Override
    public ParkingSpot findSpot(VehicleSize size) {
        return new ParkingSpot("1", VehicleSize.MEDIUM, new Bike("abcd"));
    }
}


class Bike extends Vehicle{
    public Bike(String numberPlate) {
        super(numberPlate, VehicleSize.SMALL);
    }
}

class Car extends Vehicle{

    public Car(String numberPlate) {
        super(numberPlate, VehicleSize.LARGE);
    }
}

class Truck extends  Vehicle{

    public Truck(String numberPlate) {
        super(numberPlate, VehicleSize.LARGE);
    }
}
public class ParkingLotDesign {
}
