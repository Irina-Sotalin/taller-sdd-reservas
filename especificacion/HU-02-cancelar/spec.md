# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva que hice previamente **para** liberar el laboratorio y mi cupo de reservas.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado una reserva activa de un estudiante, cuando el estudiante la cancela con al menos 1 hora de anticipación respecto a la hora de inicio, entonces el sistema elimina la reserva, libera el laboratorio para ese horario y devuelve el cupo al estudiante.
- **CA-07 · Cancelación tardía.** Dado una reserva activa de un estudiante, cuando intenta cancelarla con menos de 1 hora de anticipación respecto a la hora de inicio, entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación».
- **CA-08 · Reserva de otra persona.** Dado una reserva activa perteneciente a otro estudiante, cuando un estudiante distinto intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «No puedes cancelar la reserva de otro estudiante».
- **CA-09 · Reserva inexistente.** Dado un identificador de reserva que no existe en el sistema, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «La reserva no existe».

## Fuera de alcance

- Modificar o reprogramar el horario de una reserva existente.
- Cancelar reservas de forma masiva o por parte de un administrador.
