package rental.vehicles;

import rental.interfaces.TwoWheeledVehicles;

public class Motorcycle extends Vehicle implements TwoWheeledVehicles {

    private int engineCapacity;

    public Motorcycle(String vehicleId, String brand, String model, int baseRentalRate, boolean availabilityStatus, int engineCapacity){
        super(vehicleId, brand, model, baseRentalRate, availabilityStatus);
        this.engineCapacity = engineCapacity;
    }

    public Motorcycle(){}

    @Override
    public int calculateRentalCost(int days) {

        return (days * super.getBaseRentalRate());

    }

    public int getEngineCapacity() {
        return engineCapacity;
    }

    public void setEngineCapacity(int engineCapacity) {
        this.engineCapacity = engineCapacity;
    }

    @Override
    public String toString() {
        return "Motorcycle ID: " + super.getVehicleId() + "\n" +
                "Motorcycle Brand: " + super.getBrand() + "\n" +
                "Motorcycle Model: " + super.getModel() + "\n" +
                "Base rental rate: " + super.getBaseRentalRate() + "\n" +
                "Motorcycle Engine Capacity: " + engineCapacity + "\n";
    }
}
