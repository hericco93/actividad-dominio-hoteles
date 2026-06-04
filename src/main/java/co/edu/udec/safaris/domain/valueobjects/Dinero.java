package co.edu.udec.safaris.domain.valueobjects;

public record Dinero(double monto) {
    public Dinero {
        if (monto < 0) {
            throw new IllegalArgumentException("El dinero no puede ser un valor negativo");
        }
    }
}
