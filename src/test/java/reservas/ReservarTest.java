package reservas;

import java.time.LocalDateTime;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class ReservarTest {

    private ServicioReservas servicio;
    private LocalDateTime inicioBase;

    @Before
    public void setUp() {
        servicio = new ServicioReservas();
        inicioBase = LocalDateTime.of(2026, 12, 10, 10, 0);
    }

    @Test
    public void reservaValidaRegistraYMarcaOcupado() {
        // Verifica: CA-01
        Reserva r = servicio.reservar("ana", "LAB-1", inicioBase, 2);

        assertNotNull(servicio.buscar(r.getId()));
        assertEquals("ana", r.getEstudiante());
        assertFalse(servicio.estaLibre("LAB-1", inicioBase, inicioBase.plusHours(2)));
    }

    @Test
    public void duracionNoPermitidaRechaza() {
        // Verifica: CA-02
        try {
            servicio.reservar("ana", "LAB-1", inicioBase, 3);
            fail("Debía lanzar IllegalArgumentException");
        } catch (IllegalArgumentException ex) {
            assertEquals("La reserva debe durar 1 o 2 horas", ex.getMessage());
        }
    }

    @Test
    public void fueraDeHorarioRechaza() {
        // Verifica: CA-03
        LocalDateTime temprano = LocalDateTime.of(2026, 12, 10, 6, 0);

        try {
            servicio.reservar("ana", "LAB-1", temprano, 1);
            fail("Debía lanzar IllegalArgumentException");
        } catch (IllegalArgumentException ex) {
            assertEquals("Las reservas son en horas exactas entre las 07:00 y las 21:00", ex.getMessage());
        }
    }

    @Test
    public void laboratorioOcupadoRechaza() {
        // Verifica: CA-04
        servicio.reservar("ana", "LAB-1", inicioBase, 1);

        try {
            servicio.reservar("luis", "LAB-1", inicioBase, 1);
            fail("Debía lanzar IllegalStateException");
        } catch (IllegalStateException ex) {
            assertEquals("El laboratorio ya está reservado en ese horario", ex.getMessage());
        }
    }

    @Test
    public void limitePorEstudianteRechaza() {
        // Verifica: CA-05
        servicio.reservar("ana", "LAB-1", inicioBase, 1);
        servicio.reservar("ana", "LAB-2", inicioBase, 1);

        try {
            servicio.reservar("ana", "LAB-3", inicioBase, 1);
            fail("Debía lanzar IllegalStateException");
        } catch (IllegalStateException ex) {
            assertEquals("Ya tienes el máximo de 2 reservas", ex.getMessage());
        }
    }
}
