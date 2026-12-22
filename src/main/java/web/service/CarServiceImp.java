package web.service;

import org.springframework.stereotype.Service;
import web.dao.CarDao;
import web.model.Car;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class CarServiceImp implements CarService {

    private final CarDao carDao;

    public CarServiceImp(CarDao carDao) {
        this.carDao = carDao;
    }

    @Override
    public List<Car> getCountCars(Integer count) {
        List<Car> cars = carDao.getAllCars();
        if (count == null || count >= cars.size()) {
            return new ArrayList<>(cars);
        }

        if (count <= 0) {
            return Collections.emptyList();
        }
        // Создается отдельная копия
        return new ArrayList<>(cars.subList(0, count));
    }

}
