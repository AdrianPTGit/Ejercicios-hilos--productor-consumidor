package Ejercicio_5_Parking;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Parking p1 = new Parking();

        for (int i = 1; i <= 10; i++) {
            Car car = new Car(p1, "Coche " + i);
            Thread t = new Thread(car);
            t.start();
        }

    }
}
