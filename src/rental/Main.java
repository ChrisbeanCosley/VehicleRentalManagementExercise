package rental;

import rental.services.MainMenuService;
import rental.services.RentalService;
import rental.users.Customer;
import rental.vehicles.Car;

import java.util.Arrays;

public class Main {

    RentalService rentalService = new RentalService();
    MainMenuService mainMenu = new MainMenuService();

    public void Run(){

        mainMenu.Menu(rentalService);
    }

    public static void main(String[] args) {
        Main main = new Main();

        main.Run();
    }
}
