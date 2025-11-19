package Ejercicio_5_Parking;

public class Parking {

    private int numeroTotalEspacios = 10;
    private int espaciosDisponibles;
    private boolean estaDisponible;

    public Parking(
            int numeroTotalEspacios,
            int espaciosDisponibles,
            boolean estaDisponible  ){

        this.numeroTotalEspacios=numeroTotalEspacios;
        this.espaciosDisponibles=espaciosDisponibles;
        this.estaDisponible=estaDisponible;

        if(espaciosDisponibles == 0){
            this.estaDisponible = false;
        }else if (espaciosDisponibles >= 10){
            this.estaDisponible=true;
        }
    }
    public int quitarEspacio(){}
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
}
