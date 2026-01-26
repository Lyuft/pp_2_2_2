package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarServiceImpl implements CarService{
    @Override
    public List<Car> printNumberOfCars(String numberOfCars) {
        List<Car> carList = new ArrayList<>();
        carList.add(new Car("Toyota","Japan", 175));
        carList.add(new Car("Haval","China", 147));
        carList.add(new Car("BMW","German", 376));
        carList.add(new Car("Audi","German", 260));
        carList.add(new Car("Ford","USA", 85));

        int limit;

        if (numberOfCars == null || numberOfCars.trim().isEmpty()){
            limit = carList.size();
        } else {
            int resul = Integer.parseInt(numberOfCars.trim());
            limit = Math.min(resul, carList.size());
        }

        return carList.subList(0,limit);
    }
}
