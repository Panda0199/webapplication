package ee.mainor.level1;

public class Millionaire {

    public static void main(String[] args) {
        Garage garage = new Garage();

        Ferrari ferrari1 = new Ferrari();
        Ferrari ferrari2 = new Ferrari();

        garage.setFerrari(ferrari1);

        System.out.println("My Ferrari: " + garage.getFerrari());

        garage.addCar(ferrari1);
        garage.addCar(ferrari2);

        garage.printCars();
    }
}
        // create a Garage and put Ferrari in it.

        // print out Ferrari and make it print out sth nice (other than ee.mainor.level1.Ferrari@1c20c684)
        // add a list of cars to Garage
        // add another Ferrari to Garage
        // make Garage print out a list of cars in it

