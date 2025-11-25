package Ejercicio_5_Parking;

public class Parking {

    private int numeroTotalEspacios = 5;
    private int espaciosDisponibles = 10;
    private boolean estaDisponible = true;

    public Parking() {

        this.numeroTotalEspacios=numeroTotalEspacios;
        this.espaciosDisponibles=espaciosDisponibles;
        this.estaDisponible=estaDisponible;

        if(espaciosDisponibles == 0){
            this.estaDisponible = false;
        }else if (espaciosDisponibles >= 10){
            this.estaDisponible=false;
        }

        toString();
    }
    public synchronized int quitarEspacio(){
       return this.espaciosDisponibles--;

    }
    public synchronized int ponerEspacio(){
        return this.espaciosDisponibles++;

    }
    public int getNumeroTotalEspacios() {
        return numeroTotalEspacios;
    }

    public void setNumeroTotalEspacios(int numeroTotalEspacios) {
        this.numeroTotalEspacios = numeroTotalEspacios;
    }

    public int getEspaciosDisponibles() {
        return espaciosDisponibles;
    }

    public void setEspaciosDisponibles(int espaciosDisponibles) {
        this.espaciosDisponibles = espaciosDisponibles;
    }

    public boolean isEstaDisponible() {
        return estaDisponible;
    }

    public void setEstaDisponible(boolean estaDisponible) {
        this.estaDisponible = estaDisponible;
    }

    @Override
    public  String toString() {
        return "Parking{" +
                "numeroTotalEspacios: " + numeroTotalEspacios +
                ", espaciosDisponibles: " + espaciosDisponibles +
                ", estaDisponible: " + estaDisponible +
                '}';
    }
}
