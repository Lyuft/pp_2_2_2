package web.service;

import org.springframework.stereotype.Service;
import web.data.CarData;
import web.model.Car;

import java.util.List;

@Service
public class CarServiceImpl implements CarService{

    private final CarData carData;

    public CarServiceImpl(CarData carData) {
        this.carData = carData;
    }

    @Override
    public List<Car> printNumberOfCars(String numberOfCars) {
        List<Car> carList = carData.listOfCars();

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
