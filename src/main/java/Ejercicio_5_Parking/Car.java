package Ejercicio_5_Parking;


public class Car implements Runnable{
    private Parking parking;
    private String nombre;

    public Car(Parking parking, String nombre) {
        this.parking = parking;
        this.nombre = nombre;
    }


    @Override
    public void run() {
        System.out.println(nombre + " intentando entrar...");
        parking.quitarEspacio();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);

        }
        parking.ponerEspacio();
        System.out.println(nombre + " ha salido. Espacios: " + parking.getEspaciosDisponibles());
    }
}
