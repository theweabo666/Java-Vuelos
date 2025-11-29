package service;

import model.Reserva;
import java.util.ArrayList;

public class ReservaService {

    private ArrayList<Reserva> reservas = new ArrayList<>();

    public ArrayList<Reserva> getReservas() {
        return reservas;
    }

    public void agregarReserva(Reserva reserva) {
        reservas.add(reserva);
    }

    public boolean eliminarReserva(int index) {
        if (index >= 0 && index < reservas.size()) {
            reservas.remove(index);
            return true;
        }
        return false;
    }

    public Reserva obtenerReserva(int index) {
        if (index >= 0 && index < reservas.size()) {
            return reservas.get(index);
        }
        return null;
    }
}
