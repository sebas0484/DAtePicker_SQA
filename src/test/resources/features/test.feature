# language: es
Característica: Interacción con el calendario JQuery Datepicker

  Escenario: Reserva de una cita seleccionando una fecha en el calendario
    Dado el usuario abre la página principal del Datepicker
    Cuando selecciona el día "15" del mes actual
    Entonces el campo de fecha debe mostrar la fecha seleccionada correctamente

  Escenario: Selección de una fecha específica en un mes diferente
    Dado el usuario abre la página principal del Datepicker
    Cuando selecciona el día "10" del mes siguiente
    Entonces el campo de fecha debe mostrar la fecha seleccionada correctamente

  Escenario: Validación de campo bloqueado
    Dado el usuario abre la página principal del Datepicker
    Cuando intenta escribir manualmente una fecha en el campo de texto
    Entonces el campo de fecha debería permitir edición manual
