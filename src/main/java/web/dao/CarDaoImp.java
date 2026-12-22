package web.dao;

import org.springframework.stereotype.Repository;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CarDaoImp implements CarDao {

    private final List<Car> cars;

    public CarDaoImp() {
        cars = new ArrayList<>();
        cars.add(new Car("BMW", 5, "blue"));
        cars.add(new Car("Audi", 6, "black"));
        cars.add(new Car("Kia", 2, "white"));
        cars.add(new Car("BMW", 4, "orange"));
        cars.add(new Car("Toyota", 3, "black"));
    }

    @Override
    public List<Car> getAllCars() {
        return cars;
    }
}
