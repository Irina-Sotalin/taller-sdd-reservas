package reservas;

import java.time.LocalDateTime;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class CancelarTest {

    private ServicioReservas servicio;
    private LocalDateTime inicioBase;

    @Before
    public void setUp() {
        servicio = new ServicioReservas();
        inicioBase = LocalDateTime.of(2026, 12, 10, 10, 0);
    }

    @Test
    public void cancelarATiempoEliminaReservaLiberaHorarioYDevuelveCupo() {
        // Verifica: CA-06
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicioBase, 1);
        LocalDateTime ahoraConAnticipacion = inicioBase.minusHours(2);

        servicio.cancelar(reserva.getId(), "ana", ahoraConAnticipacion);

        assertNull(servicio.buscar(reserva.getId()));
        assertTrue(servicio.estaLibre("LAB-1", inicioBase, inicioBase.plusHours(1)));
        assertEquals(0, servicio.reservasDe("ana").size());
    }

    @Test
    public void cancelacionTardiaRechazaConMensajeExacto() {
        // Verifica: CA-07
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicioBase, 1);
        LocalDateTime ahoraTarde = inicioBase.minusMinutes(30);

        try {
            servicio.cancelar(reserva.getId(), "ana", ahoraTarde);
            fail("Debía lanzar IllegalArgumentException");
        } catch (IllegalArgumentException ex) {
            assertEquals("Solo se puede cancelar con al menos 1 hora de anticipación", ex.getMessage());
        }
    }

    @Test
    public void cancelarReservaDeOtroEstudianteRechazaConMensajeExacto() {
        // Verifica: CA-08
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicioBase, 1);
        LocalDateTime ahoraConAnticipacion = inicioBase.minusHours(3);

        try {
            servicio.cancelar(reserva.getId(), "luis", ahoraConAnticipacion);
            fail("Debía lanzar IllegalArgumentException");
        } catch (IllegalArgumentException ex) {
            assertEquals("No puedes cancelar la reserva de otro estudiante", ex.getMessage());
        }
    }

    @Test
    public void cancelarReservaInexistenteRechazaConMensajeExacto() {
        // Verifica: CA-09
        LocalDateTime ahoraConAnticipacion = inicioBase.minusHours(3);

        try {
            servicio.cancelar(99999, "ana", ahoraConAnticipacion);
            fail("Debía lanzar IllegalArgumentException");
        } catch (IllegalArgumentException ex) {
            assertEquals("La reserva no existe", ex.getMessage());
        }
    }
}
