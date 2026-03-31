package rental.vehicles;

import rental.interfaces.Insurable;
import rental.interfaces.PassengerVehicle;

public class Car extends Vehicle implements Insurable, PassengerVehicle {

    private int numberOfDoors;
    private String fuelType;
    private final int INSURANCE_COST = 50;


    @Override
    public int calculateRentalCost(int days) {

        return (days * INSURANCE_COST) + (days * super.getBaseRentalRate());

    }

    public Car(){}

    public Car(String vehicleId, String brand, String model, int baseRentalRate, boolean availabilityStatus, int numberOfDoors, String fuelType){
        super(vehicleId, brand, model, baseRentalRate, availabilityStatus);
        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
    }

    @Override
    public int calculateInsuranceCost(int days) {
        return 0;
    }

    public String getFuelType() {
        return fuelType;
    }

    public int getINSURANCE_COST() {
        return INSURANCE_COST;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public String toString() {
        return "Car ID: " + super.getVehicleId() + "\n" +
                "Car Brand: " + super.getBrand() + "\n" +
                "Car Model: " + super.getModel() + "\n" +
                "Base rental rate: " + super.getBaseRentalRate() + "\n" +
                "Fuel Type: " + fuelType + "\n" +
                "NumberOfDoors: " + numberOfDoors + "\n";
    }
}
