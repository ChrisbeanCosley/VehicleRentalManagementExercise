package rental.services;

import rental.users.Customer;
import rental.vehicles.Car;

import java.util.Scanner;

public class MainMenuService {


    public void Menu(RentalService rentalService){

        boolean menuIsRunning = true;
        Scanner input = new Scanner(System.in);
        Customer customer = new Customer();

        rentalService.populateTestData(rentalService);

        while(menuIsRunning){
            System.out.println();

            System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");

            System.out.println("Welcome to Christan's Car Rentals");

            System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");

            System.out.println();

            System.out.println("Please enter your selection \n1 - Register a new customer\n2 - View all vehicles\n3 - Rent a vehicle\n4 - Return a vehicle\n5 - Register a vehicle\n6 - Get a quote to rent a vehicle\n7 - View all customers\n8 - Exit");


            int userAnswer = input.nextInt();
            input.nextLine();

            switch (userAnswer) {

                case 1:
                    rentalService.registerCustomers();
                    break;
                case 2:
                    rentalService.viewAllVehicles();
                    break;
                case 3:
                    String customerID = customer.giveCustomerID();
                    customer.carRental(rentalService, customerID);
                    break;
                case 4:
                    String returnCustomerID = customer.giveCustomerID();
                    customer.carReturn(rentalService, returnCustomerID);
                    break;
                case 5:
                    rentalService.addVehicles();
                    break;
                case 6:
                    rentalService.calculateFees(rentalService);
                    break;
                case 7:
                    rentalService.viewAllCustomers();
                    break;
                case 8:
                    System.exit(0);
                default:
                    System.out.println("This is not a valid input");
                    continue;

            }


        }


    }

}

