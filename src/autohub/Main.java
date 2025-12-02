package autohub;

import enums.FuelType;
import enums.Transmission;
import model.Car;
import model.Review;
import repository.InMemoryRepository;
import repository.Repository;
import service.CarService;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Repository<Car> carRepo = new InMemoryRepository<>();
        Repository<Review> reviewRepo = new InMemoryRepository<>();
        CarService carService = new CarService(carRepo, reviewRepo);

        // Seed data (example)
        Car car1 = new Car(
                "Toyota",
                "Corolla",
                2021,                    // year → int
                FuelType.PETROL,          // FuelType enum
                Transmission.AUTOMATIC,   // Transmission enum
                25000                     // basePrice → double
        );

        carService.addCar(car1);

        // Console menu loop
        Scanner sc = new Scanner(System.in);
        boolean running = true;
        while(running) {
            System.out.println("1) List cars");
            System.out.println("2) Filter cars");
            System.out.println("3) Add review");
            System.out.println("4) Top 3 by rating");
            System.out.println("5) Average rating per model"); // ← buraya əlavə et
            System.out.println("6) Exit"); // exit indi 6-cı


            int choice = sc.nextInt();
            switch(choice) {
                case 1: /* list cars */ break;
                case 2: /* filter cars */ break;
                case 3: /* add review */ break;
                case 4: /* top 3 by rating */ break;
                case 5:
                    System.out.println("\n--- Average rating per model ---");
                    carService.getAverageRatingPerModel().forEach((model, avg) ->
                            System.out.println(model + " | Avg rating: " + avg)
                    );
                    break;
                case 6: running = false; break;
            }
        }
    }
}
