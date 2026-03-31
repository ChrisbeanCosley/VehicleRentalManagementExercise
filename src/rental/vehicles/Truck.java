package rental.vehicles;

import rental.interfaces.HeavyDutyVehicles;
import rental.interfaces.Insurable;

public class Truck extends Vehicle implements Insurable, HeavyDutyVehicles {

    private int loadCapacity;
    private final int INSURANCE_COST = 100;

    public Truck(String vehicleId, String brand, String model, int baseRentalRate, boolean availabilityStatus, int loadCapacity){
        super(vehicleId, brand, model, baseRentalRate, availabilityStatus);
        this.loadCapacity = loadCapacity;
    }

    public Truck(){}


    @Override
    public int calculateRentalCost(int days) {

        return (days * INSURANCE_COST) + (days * super.getBaseRentalRate());

    }

    @Override
    public int calculateInsuranceCost(int days) {
        return 0;
    }

    public int getINSURANCE_COST() {
        return INSURANCE_COST;
    }

    public int getLoadCapacity() {
        return loadCapacity;
    }

    public void setLoadCapacity(int loadCapacity) {
        this.loadCapacity = loadCapacity;
    }

    @Override
    public String toString() {
        return "Truck ID: " + super.getVehicleId() + "\n" +
                "Truck Brand: " + super.getBrand() + "\n" +
                "Truck Model: " + super.getModel() + "\n" +
                "Truck rental rate: " + super.getBaseRentalRate() + "\n" +
                "Truck Load Capacity: " + loadCapacity + "\n";
    }
}
