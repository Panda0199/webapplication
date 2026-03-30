package ee.mainor.level1;

import java.util.ArrayList;
import java.util.List;

public class Garage {
    private Ferrari ferrari;
    private List<Ferrari> cars = new ArrayList<>();

    public void setFerrari(Ferrari ferrari) {
        this.ferrari = ferrari;
    }

    public Ferrari getFerrari() {
        return ferrari;
    }

    public void addCar(Ferrari ferrari) {
        cars.add(ferrari);
    }

    public void printCars() {
        System.out.println("Cars in garage:");
        for (Ferrari car : cars) {
            System.out.println(car);
        }
    }
}