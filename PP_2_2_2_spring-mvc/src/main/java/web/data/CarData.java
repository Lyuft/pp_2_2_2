package web.data;

import org.springframework.stereotype.Component;
import web.model.Car;

import java.util.List;

@Component
public class CarData {

    public List<Car> listOfCars(){

        return List.of(
                new Car("Toyota", "Japan", 175),
                new Car("Haval", "China", 147),
                new Car("BMW", "Germany", 376),
                new Car("Audi", "Germany", 260),
                new Car("Ford", "USA", 85)
        );
    }
}
