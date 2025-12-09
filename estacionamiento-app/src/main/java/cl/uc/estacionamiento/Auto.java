package cl.uc.estacionamiento;

public class Auto {
    private String patente;
    private TipoVehiculo tipo;

    public Auto(String patente, TipoVehiculo tipo) {
        this.patente = patente;
        this.tipo = tipo;
    }

    public String getPatente() {
        return patente;
    }

    public TipoVehiculo getTipo() {
        return tipo;
    }
}
