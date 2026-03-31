package rental.services;

import rental.interfaces.HeavyDutyVehicles;
import rental.interfaces.PassengerVehicle;
import rental.interfaces.TwoWheeledVehicles;
import rental.users.Customer;
import rental.users.PremiumCustomer;
import rental.vehicles.Car;
import rental.vehicles.Motorcycle;
import rental.vehicles.Truck;
import rental.vehicles.Vehicle;

import java.util.Scanner;

public class RentalService {

    private Vehicle[] allVehicles = new Vehicle[20];
    private static int storedVehicles = 0;
    private Customer[] allCustomers = new Customer[20];
    private static int storedCustomers = 0;
    Scanner input = new Scanner(System.in);


    public void addVehicles(){

        boolean addMoreVehicles = true;

            Vehicle currentVehicle = null;


                while (addMoreVehicles) {

                    if (storedVehicles < allVehicles.length){

                    String vehicleType;

                    System.out.println("You will now be able to create new vehicles, please select which type of vehicle you would like to add? \n1 - Car\n2 - Motorcycle\n3 - Truck");

                    int vehicleSelection = input.nextInt();
                    input.nextLine();

                    if (vehicleSelection == 1) {

                        currentVehicle = new Car();
                        vehicleType = "car";

                    } else if (vehicleSelection == 2) {

                        currentVehicle = new Motorcycle();
                        vehicleType = "motorcycle";

                    } else if (vehicleSelection == 3) {

                        currentVehicle = new Truck();
                        vehicleType = "truck";

                    } else {

                        System.out.println("Please enter a valid input");
                        continue; // the code will loop until a valid input is entered

                    }

                        //the following code checks if the vehicle id is unique

                        boolean userAssignedId = false;
                        boolean idIsUnique = false;
                        while(!userAssignedId){

                            System.out.println("Enter the " + vehicleType + " Identification Number (VIN): ");

                            String vin = input.nextLine();

                            for (Vehicle vehicle : allVehicles){

                                if ( vehicle != null && vin.equalsIgnoreCase(vehicle.getVehicleId())) {

                                    System.out.println("This VIN is already registered, please check the number and try again");
                                    idIsUnique = false;
                                    break;

                                }

                                idIsUnique = true;
                            }

                            if (idIsUnique){
                                currentVehicle.setVehicleId(vin);
                                userAssignedId = true;
                            }


                        }




                    System.out.println("Enter the " + vehicleType + " brand: ");

                    String brand = input.nextLine();
                    currentVehicle.setBrand(brand);

                    System.out.println("Enter the " + vehicleType + " model: ");

                    String model = input.nextLine();
                    currentVehicle.setModel(model);

                    System.out.println("Enter the " + vehicleType + " base rental rate: ");

                    int baseRate = input.nextInt();
                    input.nextLine();
                    currentVehicle.setBaseRentalRate(baseRate);

                    currentVehicle.setAvailabilityStatus(true);

                    //now I want to check if the currentVehicle is a car, motorcycle or truck to assign the unique instance variables

                    if (currentVehicle instanceof PassengerVehicle){

                        System.out.println("Enter the " + vehicleType + " number of doors: ");
                        int numDoors = input.nextInt();
                        input.nextLine();

                        ((Car) currentVehicle).setNumberOfDoors(numDoors);

                        System.out.println("Enter the " + vehicleType + " fuel type: ");
                        String fuelType = input.nextLine();

                        ((Car) currentVehicle).setFuelType(fuelType);
                    }

                    if (currentVehicle instanceof TwoWheeledVehicles){

                        System.out.println("Enter the " + vehicleType + " engine capacity: ");
                        int engineCapacity = input.nextInt();
                        input.nextLine();

                        ((Motorcycle) currentVehicle).setEngineCapacity(engineCapacity);
                    }

                    if (currentVehicle instanceof HeavyDutyVehicles){

                        System.out.println("Enter the " + vehicleType + "load capacity: ");
                        int loadCapacity = input.nextInt();
                        input.nextLine();

                        ((Truck) currentVehicle).setLoadCapacity(loadCapacity);
                    }


                        System.out.println("Your vehicle has been created with the following details: \n" + currentVehicle);

                        for (int i = 0; i < allVehicles.length; i++) {

                            if (storedVehicles < allVehicles.length) {

                                if (allVehicles[i] == null) {

                                    allVehicles[i] = currentVehicle;
                                    storedVehicles += 1;
                                    break;

                                }
                            } else {

                                System.out.println("You cannot add any more vehicles as your storage is full");
                                break;
                            }

                        }


                    boolean continueLoop = false;

                    while(true) {

                        System.out.println("Would you like to create another vehicle? \n1 - Yes\n2 - No");

                        int answer = input.nextInt();
                        input.nextLine();

                        if (answer == 1 || answer == 2){

                            if (answer == 1){

                                continueLoop = true;
                                break;


                            } else {

                                continueLoop = false;

                                break;


                            }


                        } else {

                            System.out.println("Please enter a valid input");

                        }
                    }

                    if (continueLoop == false){

                        addMoreVehicles = false;

                    } else {

                        continue;
                    }

                    } else {

                        System.out.println("You cannot add any more vehicles as your storage is full");
                        break;
                    }



                }

    }

    public void registerCustomers(){

        boolean addMoreCustomers = true;

        Customer currentCustomer = new Customer();

        while (addMoreCustomers) {

            if (storedVehicles < allVehicles.length) {

                System.out.println("You will now be able to register new customers");

                boolean validInput = false;


                while (!validInput){

                    System.out.println("Is the customer a Premium Customer? 1 - Yes / 2 - No?");
                    int answer = input.nextInt();
                    input.nextLine();

                    if (answer == 1){

                        currentCustomer = new PremiumCustomer();
                        validInput = true;

                    } else if (answer == 2) {

                        validInput = true;

                    } else {

                        System.out.println("This is not a valid input");
                        continue;
                    }

                }

                //the following code checks if the user id is unique

                boolean userAssignedId = false;
                boolean idIsUnique = false;
                while(!userAssignedId){

                    System.out.println("Enter the customer ID: ");
                    String id = input.nextLine();
                    for (Customer customer : allCustomers){

                            if ( customer != null && id.equalsIgnoreCase(customer.getCustomerId())) {

                                System.out.println("This ID is already registered, please check the number and try again");
                                idIsUnique = false;
                                break;

                            }

                            idIsUnique = true;
                    }

                    if (idIsUnique){
                        currentCustomer.setCustomerId(id);
                        userAssignedId = true;
                    }


                }

                System.out.println("Enter the customer name: ");

                String name = input.nextLine();
                currentCustomer.setName(name);

                System.out.println("Enter the customer license number: ");

                String licenseNo = input.nextLine();
                currentCustomer.setLicenseNumber(licenseNo);


                System.out.println("Your customer has been registered with the following details: \n" + currentCustomer);

                for (int i = 0; i < allCustomers.length; i++) {

                    if (storedCustomers < allCustomers.length) {

                        if (allCustomers[i] == null) {

                            allCustomers[i] = currentCustomer;
                            storedCustomers += 1;
                            break;

                        }
                    } else {

                        System.out.println("You cannot register any new customers as your storage is full");
                        break;
                    }

                }

                boolean continueLoop = false;

                while (true) {

                    System.out.println("Would you like to register another customer? \n1 - Yes\n2 - No");

                    int answer = input.nextInt();
                    input.nextLine();

                    if (answer == 1 || answer == 2) {

                        if (answer == 1) {

                            continueLoop = true;
                            break;


                        } else {

                            continueLoop = false;

                            break;


                        }


                    } else {

                        System.out.println("Please enter a valid input");

                    }
                }

                if (continueLoop == false) {

                    addMoreCustomers = false;

                } else {

                    continue;
                }

            } else {

                System.out.println("You cannot register any new customers as your storage is full");
                break;

            }


        }



    }

    public void viewAllVehicles(){

        int vehicleCount = 0;

        for (Vehicle vehicle : allVehicles){

            if (vehicle != null) {

                ++vehicleCount;
                System.out.println("-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+");
                System.out.println(vehicleCount + ": " + vehicle.getBrand() + " " + vehicle.getModel());
                System.out.println("Vehicle ID: " + vehicle.getVehicleId());
                System.out.println("Base Rate: " + vehicle.getBaseRentalRate());
                boolean available = vehicle.getAvailabilityStatus();
                if (available){
                    System.out.println("Vehicle Status: AVAILABLE" );
                } else {
                    System.out.println("Vehicle Status: RENTED" );
                }
                System.out.println("Brand: " + vehicle.getBrand());
                System.out.println("Model: " + vehicle.getModel());
                if (vehicle instanceof PassengerVehicle){

                    System.out.println("Number of doors: " + ((Car) vehicle).getNumberOfDoors());
                    System.out.println("Fuel Type: " + ((Car) vehicle).getFuelType());
                }

                if (vehicle instanceof TwoWheeledVehicles){

                    System.out.println("Engine Capacity: " + ((Motorcycle) vehicle).getEngineCapacity());

                }

                if (vehicle instanceof HeavyDutyVehicles){

                    System.out.println("Load Capacity: " + ((Truck) vehicle).getLoadCapacity());

                }
                System.out.println("-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+");
                System.out.println();

            }
        }

    }

    public void viewAllCustomers(){
        int customerCount = 0;

        for (Customer customer : allCustomers){

            if (customer != null) {

                ++customerCount;
                System.out.println("-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+");
                System.out.println(customerCount + ": " + customer.getName());
                System.out.println("Customer ID: " + customer.getCustomerId());
                System.out.println("Customer License Number: " + customer.getLicenseNumber());

                if (customer instanceof PremiumCustomer){

                    System.out.println("Premium customer discount: " + ((PremiumCustomer) customer).getDISCOUNT_AMOUNT());

                }

                System.out.println("-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+-+H+");
                System.out.println();

            }
        }
    }

    public void populateTestData(RentalService rentalService) {

        rentalService.getAllVehicles()[0] =
                new Car("1234", "Renault", "Clio", 200, true, 5, "petrol");

        rentalService.getAllVehicles()[1] =
                new Car("2345", "Mini Cooper", "Countryman", 300, true, 5, "diesel");

        rentalService.getAllVehicles()[2] =
                new Car("3456", "BMW", "5 Series", 400, true, 5, "petrol");

        rentalService.getAllVehicles()[3] =
                new Motorcycle("4567", "Kawasaki", "Ninja", 100, true, 249);

        rentalService.getAllVehicles()[4] =
                new Truck("5678", "Freightliner", "Cascadia", 600, true, 40);



        rentalService.getAllCustomers()[0] =
                new Customer("111", "Stephen Segal", "34567889");

        rentalService.getAllCustomers()[1] =
                new Customer("222", "Scarlett Johansen", "12334687");

        rentalService.getAllCustomers()[2] =
                new Customer("333", "Michael Jordan", "35862921");
    }

    public void calculateFees(RentalService rentalService){

        double total = 0;
        double discount = 0;

        System.out.println("Please enter the vehicle ID of the selected rental vehicle: ");

        String vehicleId = input.nextLine();

        boolean vehicleExists = false;

        System.out.println("Is the customer a premium customer? 1 - Yes / 2 - No");

        int customerAnswer = input.nextInt();
        input.nextLine();

        while (true) {

            if (customerAnswer == 1){

                discount = 0.10;
                break;

            } else if (customerAnswer == 2){

                discount = 0;
                break;

            } else {

                System.out.println("Please enter a valid input");
            }
        }



        for (int i = 0; i < rentalService.getAllVehicles().length; i++) {

            if (rentalService.getAllVehicles()[i] != null) {

                if (rentalService.getAllVehicles()[i].getVehicleId().equals(vehicleId)) {
                    vehicleExists = true;

                    System.out.println("Enter the requested number of days that the vehicle will be rented");

                    int answer = input.nextInt();
                    input.nextLine();

                    Vehicle vehicle = rentalService.getAllVehicles()[i];


                    if (vehicle instanceof PassengerVehicle){

                        total = ((Car) vehicle).calculateRentalCost(answer);
                        System.out.println("The " + vehicle.getBrand() + " " + vehicle.getModel() + " will cost " + (total - (total * discount)) + " to rent");
                    }

                    if (vehicle instanceof TwoWheeledVehicles){

                        total = ((Motorcycle) vehicle).calculateRentalCost(answer);
                        System.out.println("The " + vehicle.getBrand() + " " + vehicle.getModel() + " will cost " + (total - (total * discount)) + " to rent");

                    }

                    if (vehicle instanceof HeavyDutyVehicles){

                        total = ((Truck) vehicle).calculateRentalCost(answer);
                        System.out.println("The " + vehicle.getBrand() + " " + vehicle.getModel() + " will cost " + (total - (total * discount)) + " to rent");
                    }

                }

            }

        }


        if (vehicleExists == false) {

            System.out.println("This vehicle does not exist.");
            return;
        }


    }



    public Customer[] getAllCustomers() {
        return allCustomers;
    }

    public Vehicle[] getAllVehicles() {
        return allVehicles;
    }
}


