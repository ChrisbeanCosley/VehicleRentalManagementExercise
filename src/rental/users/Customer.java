package rental.users;

import rental.interfaces.HeavyDutyVehicles;
import rental.interfaces.PassengerVehicle;
import rental.interfaces.TwoWheeledVehicles;
import rental.services.RentalService;
import rental.vehicles.Car;
import rental.vehicles.Motorcycle;
import rental.vehicles.Truck;
import rental.vehicles.Vehicle;

import java.awt.*;
import java.util.Scanner;

public class Customer {

    private String customerId;
    private String name;
    private String licenseNumber;
    private Vehicle[] vehicleList = new Vehicle[5];
    private int rentedVehicleCounter = 0;
    Scanner input = new Scanner(System.in);

    public Customer(String customerId, String name, String licenseNumber){

        this.name = name;
        this.customerId = customerId;
        this.licenseNumber = licenseNumber;

    }

    public Customer(){}


    public String giveCustomerID(){

        System.out.println("Please enter the customer ID: ");

        return input.nextLine();
    }


    public void carRental(RentalService rentalService, String customerId){

        Customer currentCustomer = null;


            for (int i = 0; i < rentalService.getAllCustomers().length; i++) {

                if (rentalService.getAllCustomers()[i] != null && rentalService.getAllCustomers()[i].getCustomerId().equals(customerId)) {

                    currentCustomer = rentalService.getAllCustomers()[i];
                    break;
                }
            }

            if (currentCustomer == null) {

                System.out.println("This customer does not exist, please add this user before attempting rental");
                return;
            }

            System.out.println("Please enter the vehicle ID of the selected rental vehicle: ");

            String vehicleId = input.nextLine();

            boolean vehicleExists = false;


            for (int i = 0; i < rentalService.getAllVehicles().length; i++) {

                if (rentalService.getAllVehicles()[i] != null) {

                    if (rentalService.getAllVehicles()[i].getVehicleId().equals(vehicleId)) {
                        vehicleExists = true;

                        if (!rentalService.getAllVehicles()[i].getAvailabilityStatus()) {

                            System.out.println("This vehicle is currently rented out, please choose a new vehicle");
                            return;
                        }

                        if (currentCustomer.getRentedVehicleCounter() < 5) {

                            int rentalIndex = currentCustomer.getRentedVehicleCounter();
                            currentCustomer.setRentedVehicleCounter(rentalIndex + 1);
                            rentalService.getAllVehicles()[i].setAvailabilityStatus(false);
                            System.out.println(currentCustomer.getName() + " has successfully rented a " + rentalService.getAllVehicles()[i].getModel() + " and has " + currentCustomer.getRentedVehicleCounter() + " vehicle(s) rented.");

                            return;

                        } else {

                            System.out.println("This user has the maximum number of cars rented, and thus cannot rent any more vehicles.");
                            return;
                        }

                    }
                }

            }

            if (vehicleExists == false) {

                System.out.println("This vehicle does not exist.");
                return;
            }
    }

    public void carReturn(RentalService rentalService, String customerId){

        double total = 0;
        double discount = 0;

        Customer currentCustomer = null;


        for (int i = 0; i < rentalService.getAllCustomers().length; i++) {

            if (rentalService.getAllCustomers()[i] != null && rentalService.getAllCustomers()[i].getCustomerId().equals(customerId)) {

                currentCustomer = rentalService.getAllCustomers()[i];
                break;
            }
        }

        if (currentCustomer == null) {

            System.out.println("This customer does not exist, please add this user before attempting rental");
            return;
        }

        if (currentCustomer instanceof PremiumCustomer){

            discount = 0.10;

        }

        System.out.println("Please enter the vehicle ID of the returned rental vehicle: ");

        String vehicleId = input.nextLine();

        boolean vehicleExists = false;


        for (int i = 0; i < rentalService.getAllVehicles().length; i++) {

            if (rentalService.getAllVehicles()[i] != null) {

                if (rentalService.getAllVehicles()[i].getVehicleId().equals(vehicleId)) {
                    vehicleExists = true;

                    int rentalIndex = currentCustomer.getRentedVehicleCounter();
                    currentCustomer.setRentedVehicleCounter(rentalIndex - 1);
                    rentalService.getAllVehicles()[i].setAvailabilityStatus(true);

                    System.out.println("Enter the number of days that the vehicle was rented for");

                    int answer = input.nextInt();
                    input.nextLine();

                    Vehicle vehicle = rentalService.getAllVehicles()[i];

                    if (vehicle instanceof PassengerVehicle){

                        total = ((Car) vehicle).calculateRentalCost(answer);
                        System.out.println("The customer owes " + (total - (total * discount)) + " for renting the " + vehicle.getBrand() + " " + vehicle.getModel());
                    }

                    if (vehicle instanceof TwoWheeledVehicles){

                        total = ((Motorcycle) vehicle).calculateRentalCost(answer);
                        System.out.println("The customer owes " + (total - (total * discount)) + " for renting the " + vehicle.getBrand() + " " + vehicle.getModel());

                    }

                    if (vehicle instanceof HeavyDutyVehicles){

                        total = ((Truck) vehicle).calculateRentalCost(answer);
                        System.out.println("The customer owes " + (total - (total * discount)) + " for renting the " + vehicle.getBrand() + " " + vehicle.getModel());
                    }
                        System.out.println(currentCustomer.getName() + " has successfully returned a " + rentalService.getAllVehicles()[i].getModel() + " and has " + currentCustomer.getRentedVehicleCounter() + " vehicle(s) rented.");

                        return;



                }
            }

        }

        if (vehicleExists == false) {

            System.out.println("This vehicle does not exist.");
            return;
        }

    }

    public String getCustomerId() {
        return customerId;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public String getName() {
        return name;
    }

    public int getRentedVehicleCounter() {
        return rentedVehicleCounter;
    }

    public Vehicle[] getVehicleList() {
        return vehicleList;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRentedVehicleCounter(int rentedVehicleCounter) {
        this.rentedVehicleCounter = rentedVehicleCounter;
    }


    @Override
    public String toString() {
        return "Customer ID: " + customerId + "\n" +
                "Customer Name: " + name + "\n" +
                "Customer License Number: " + licenseNumber;
    }
}
