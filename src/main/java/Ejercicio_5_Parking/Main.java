package Ejercicio_5_Parking;

public class Main {

    public static void main(String[] args) {
        Parking p1 = new Parking();
        Car car1 = new Car(p1);
        car1.entrarParking();
        System.out.println(p1.toString());

    }
}
