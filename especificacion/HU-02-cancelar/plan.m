# Plan técnico · HU-02 · Cancelar una reserva

## Diseño

La lógica de cancelación vivirá en la clase `ServicioReservas`, respetando la constitución del proyecto (la hora actual se recibe como parámetro y no se usa `LocalDateTime.now()`).

### Método nuevo en `ServicioReservas`

```java
public void cancelar(int idReserva, String estudiante, LocalDateTime ahora)
