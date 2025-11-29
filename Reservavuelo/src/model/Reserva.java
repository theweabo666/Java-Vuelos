package model;

public class Reserva {
    private String nombrePasajero;
    private String ciudadOrigen;
    private String ciudadDestino;
    private String fechaVuelo;
    private String asientoPasajero;
    private int cantidadPasajeros;
    private double precioPorPasajero;
    private double costoTotal;

    // Constructor vacío
    public Reserva() {}

    // Constructor con parámetros
    public Reserva(String nombrePasajero, String ciudadOrigen, String ciudadDestino,
                   String fechaVuelo, String asientoPasajero, int cantidadPasajeros,
                   double precioPorPasajero) {

        this.nombrePasajero = nombrePasajero;
        this.ciudadOrigen = ciudadOrigen;
        this.ciudadDestino = ciudadDestino;
        this.fechaVuelo = fechaVuelo;
        this.asientoPasajero = asientoPasajero;
        this.cantidadPasajeros = cantidadPasajeros;
        this.precioPorPasajero = precioPorPasajero;

        recalcularCosto();
    }

    // Getters y Setters
    public String getNombrePasajero() { return nombrePasajero; }
    public void setNombrePasajero(String nombrePasajero) { this.nombrePasajero = nombrePasajero; }

    public String getCiudadOrigen() { return ciudadOrigen; }
    public void setCiudadOrigen(String ciudadOrigen) { this.ciudadOrigen = ciudadOrigen; }

    public String getCiudadDestino() { return ciudadDestino; }
    public void setCiudadDestino(String ciudadDestino) { this.ciudadDestino = ciudadDestino; }

    public String getFechaVuelo() { return fechaVuelo; }
    public void setFechaVuelo(String fechaVuelo) { this.fechaVuelo = fechaVuelo; }

    public String getAsientoPasajero() { return asientoPasajero; }
    public void setAsientoPasajero(String asientoPasajero) { this.asientoPasajero = asientoPasajero; }

    public int getCantidadPasajeros() { return cantidadPasajeros; }
    public void setCantidadPasajeros(int cantidadPasajeros) {
        this.cantidadPasajeros = cantidadPasajeros;
        recalcularCosto();
    }

    public double getPrecioPorPasajero() { return precioPorPasajero; }
    public void setPrecioPorPasajero(double precioPorPasajero) {
        this.precioPorPasajero = precioPorPasajero;
        recalcularCosto();
    }

    public double getCostoTotal() { return costoTotal; }

    // Lógica de negocio
    public void recalcularCosto() {
        this.costoTotal = this.precioPorPasajero * this.cantidadPasajeros;
    }

    public double aplicarDescuentoTemporada() {
        double descuento = 0;
        String fechaLower = fechaVuelo.toLowerCase();

        if (fechaLower.contains("mayo") || fechaLower.contains("junio") ||
                fechaLower.contains("julio") || fechaLower.contains("agosto") ||
                fechaLower.contains("septiembre")) {

            descuento = costoTotal * 0.15;
            costoTotal -= descuento;
        }

        return descuento;
    }

    public double aplicarRecargoFinDeSemana() {
        double recargo = 0;
        String fechaLower = fechaVuelo.toLowerCase();

        if (fechaLower.contains("sábado") || fechaLower.contains("sabado") ||
                fechaLower.contains("domingo")) {

            recargo = costoTotal * 0.10;
            costoTotal += recargo;
        }

        return recargo;
    }

    @Override
    public String toString() {
        return "Pasajero: " + nombrePasajero +
                "\nOrigen: " + ciudadOrigen +
                "\nDestino: " + ciudadDestino +
                "\nFecha del vuelo: " + fechaVuelo +
                "\nAsiento: " + asientoPasajero +
                "\nCantidad: " + cantidadPasajeros +
                "\nPrecio por pasajero: $" + precioPorPasajero +
                "\nTotal a pagar: $" + costoTotal;
    }
}
