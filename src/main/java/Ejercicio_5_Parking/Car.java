package Ejercicio_5_Parking;


public class Car {
    private Parking parking;

    public Car(Parking parking) {
        this.parking = parking;
    }

    public  synchronized int entrarParking(){
        return parking.quitarEspacio();
    }
    public  synchronized int salirParking(){
        return parking.ponerEspacio();
    }
}
