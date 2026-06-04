package co.edu.udec.safaris.domain.model;

import co.edu.udec.safaris.domain.valueobjects.Periodo;

public class Estancia {
    private final String id;
    private final Reserva reservaAsociada;
    private Periodo periodoEstancia;

    public Estancia(String id, Reserva reservaAsociada, Periodo periodoEstancia) {
        this.id = id;
        this.reservaAsociada = reservaAsociada;
        this.periodoEstancia = periodoEstancia;
    }

    public String getId() { return id; }
    public Periodo getPeriodoEstancia() { return periodoEstancia; }
    public Reserva getReservaAsociada() { return reservaAsociada; }
}