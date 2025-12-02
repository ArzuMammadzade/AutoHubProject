package service;

import enums.SortField;
import model.Car;
import model.Review;
import repository.Repository;
import util.Criteria;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class CarService {
    private final Repository<Car> cars;
    private final Repository<Review> reviews;

    public CarService(Repository<Car> cars, Repository<Review> reviews) {
        this.cars = cars;
        this.reviews = reviews;
    }

    // Add car
    public Car addCar(Car c) {
        return cars.save(c);
    }

    // Add review
    public Review addReview(Review r) {
        return reviews.save(r);
    }

    // Average rating for a car
    public OptionalDouble getAverageRating(UUID carId) {
        return reviews.findAll().stream()
                .filter(r -> r.getCarId().equals(carId))
                .mapToInt(Review::getRating)
                .average();
    }

    // Filter by custom criteria (lambda)
    public List<Car> filter(Criteria<Car> c) {
        return cars.findAll().stream()
                .filter(c::test)
                .collect(Collectors.toList());
    }

    // Search by Predicate
    public List<Car> search(Predicate<Car> p) {
        return cars.findAll().stream()
                .filter(p)
                .collect(Collectors.toList());
    }

    // Transform (for discounts or promotions)
    public List<Car> transform(Function<Car, Car> f) {
        return cars.findAll().stream()
                .map(f)
                .collect(Collectors.toList());
    }

    // Sort by chosen SortField
    public List<Car> sortBy(SortField field, boolean ascending) {
        Comparator<Car> comp = comparatorFor(field);
        if (!ascending) comp = comp.reversed();
        return cars.findAll().stream()
                .sorted(comp)
                .collect(Collectors.toList());
    }

    // Top N by rating
    public List<Car> topNByRating(int n) {
        return cars.findAll().stream()
                .sorted(Comparator.comparingDouble(
                                (Car c) -> getAverageRating(c.getId()).orElse(0.0))
                        .reversed())
                .limit(n)
                .collect(Collectors.toList());
    }

    // Group reviews by car
    public Map<Car, List<Review>> groupReviewsByCar() {
        return cars.findAll().stream()
                .collect(Collectors.toMap(
                        car -> car,
                        car -> reviews.findAll().stream()
                                .filter(r -> r.getCarId().equals(car.getId()))
                                .collect(Collectors.toList())
                ));
    }

    // Get all unique brands
    public Set<String> allBrands() {
        return cars.findAll().stream()
                .map(Car::getBrand)
                .collect(Collectors.toSet());
    }
    // --- Average rating per model ---
    public Map<String, Double> getAverageRatingPerModel() {
        return cars.findAll().stream()
                .collect(Collectors.groupingBy(
                        Car::getModel, // modelə görə qruplaşdırır
                        Collectors.averagingDouble(car -> getAverageRating(car.getId()).orElse(0.0))
                ));
    }

    // Comparator builder
    public static Comparator<Car> comparatorFor(SortField f) {
        switch (f) {
            case BRAND:
                return Comparator.comparing(Car::getBrand)
                        .thenComparing(Car::getModel);
            case MODEL:
                return Comparator.comparing(Car::getModel);
            case YEAR:
                return Comparator.comparingInt(Car::getYear);
            case PRICE:
                return Comparator.comparingDouble(Car::getBasePrice);
            case RATING:
                // compare by average rating (0.0 if missing)
                return Comparator.comparingDouble(c -> 0.0); // placeholder, can be replaced in context
            default:
                throw new IllegalArgumentException("Unknown field: " + f);
        }
    }
}
