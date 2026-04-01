package ee.mainor.level1;

public class Millionaire {

    public static void main(String[] args) {
        //todo create a Garage.
        Garage garage = new Garage();


        Ferrari ferrari = new Ferrari();
        garage.setFerrari(ferrari);

        Ferrari myFerrari = garage.getFerrari();

        myFerrari.drive();
        myFerrari.drift();
        myFerrari.accelerate();
    }
}