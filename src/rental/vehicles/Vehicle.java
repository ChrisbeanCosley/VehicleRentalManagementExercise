package rental.vehicles;

public abstract class Vehicle {

    private String vehicleId;
    private String brand;
    private String model;
    private int baseRentalRate;
    private boolean availabilityStatus;

    public Vehicle(String vehicleId, String brand, String model, int baseRentalRate, boolean availabilityStatus) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.baseRentalRate = baseRentalRate;
        this.availabilityStatus = availabilityStatus;
    }
    public Vehicle(){}

    public void RentAVehicle(){}

    public void ReturnAVehicle(){}

    public abstract int calculateRentalCost(int days);

    public boolean getAvailabilityStatus() {
        return availabilityStatus;
    }

    public int getBaseRentalRate() {
        return baseRentalRate;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setAvailabilityStatus(boolean availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }

    public void setBaseRentalRate(int baseRentalRate) {
        this.baseRentalRate = baseRentalRate;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }


}
