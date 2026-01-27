package web.model;


public class Car {
    private String carBrand;
    private String madeCountry;
    private int power;

    public Car() {

    }

    public Car(String carBrand, String madeCountry, int power) {
        this.carBrand = carBrand;
        this.madeCountry = madeCountry;
        this.power = power;
    }

    public String getCarBrand() {
        return carBrand;
    }

    public void setCarBrand(String carBrand) {
        this.carBrand = carBrand;
    }

    public String getMadeCountry() {
        return madeCountry;
    }

    public void setMadeCountry(String madeCountry) {
        this.madeCountry = madeCountry;
    }

    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = power;
    }

}
