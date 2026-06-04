package co.edu.udec.safaris.domain;

import co.edu.udec.safaris.domain.exceptions.ReglaNegocioException;
import co.edu.udec.safaris.domain.factory.ReservaFactory;
import co.edu.udec.safaris.domain.model.Estancia;
import co.edu.udec.safaris.domain.model.Reserva;
import co.edu.udec.safaris.domain.specification.EstanciaCumpleFechasReservaSpecification;
import co.edu.udec.safaris.domain.valueobjects.Dinero;
import co.edu.udec.safaris.domain.valueobjects.Periodo;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SafariDomainTest {

    @Test
    void debeFallarAlCrearPeriodoConFechaInicioPosterior() {
        // Regla: La fecha de inicio no puede ser mayor a la fecha de fin
        LocalDate inicio = LocalDate.of(2023, 10, 20);
        LocalDate fin = LocalDate.of(2023, 10, 15);

        assertThatThrownBy(() -> new Periodo(inicio, fin))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("no puede ser posterior");
    }

    @Test
    void debeFallarAlCrearReservaSinSenalValida() {
        // Regla: Factory debe exigir una señal monetaria mayor a cero
        Periodo periodo = new Periodo(LocalDate.of(2023, 10, 10), LocalDate.of(2023, 10, 15));
        Dinero senalInvalida = new Dinero(0); // Cero dinero

        assertThatThrownBy(() -> ReservaFactory.crearReservaConSenal("C1", "H1", periodo, senalInvalida))
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessageContaining("mayor a cero");
    }

    @Test
    void estanciaNoDebeSuperarFechasDeReserva() {
        // 1. Creamos una Reserva del 10 al 20 de Octubre
        Periodo periodoReserva = new Periodo(LocalDate.of(2023, 10, 10), LocalDate.of(2023, 10, 20));
        Dinero senal = new Dinero(50.0);
        Reserva reserva = ReservaFactory.crearReservaConSenal("C1", "H1", periodoReserva, senal);

        // 2. Intentamos crear una estancia que se pasa de la fecha (hasta el 22 de Octubre)
        Periodo periodoEstancia = new Periodo(LocalDate.of(2023, 10, 10), LocalDate.of(2023, 10, 22));
        Estancia estancia = new Estancia("E1", reserva, periodoEstancia);

        // 3. Validamos usando nuestro patrón Specification
        EstanciaCumpleFechasReservaSpecification spec = new EstanciaCumpleFechasReservaSpecification();
        boolean esValida = spec.esSatisfechaPor(estancia);

        // Debería ser falso porque se pasó de la fecha
        assertThat(esValida).isFalse();
    }
}