package web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import web.service.CarService;

@Controller
public class CarController {

    @Autowired
    private CarService carService;

    @GetMapping(value = "/carList")
    public String printCarList(@RequestParam("numberOfCars") String numberOfCars, ModelMap model){

        model.addAttribute("cars", carService.printNumberOfCars(numberOfCars));

        return "carList";
    }

    @GetMapping(value = "/cars")
    public String askNumbersOfCars(){
        return "ask-number-car";
    }
}
