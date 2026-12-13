# Pruebas de Validacion - FinanzaFamiliarValidado

Evidencia: GA7-220501096-AA3-EV02 | Autor: Raul Ricardo Gomez Zamudio (ADSO - Ficha 3336061)

| ID | Caso | Entrada | Esperado | Estado |
|---|---|---|---|---|
| CP-01 | Movimiento valido | Gasto 120000 | HTTP 201 Created | APROBADO |
| CP-02 | Monto negativo | Monto -500 | HTTP 400 Bad Request | APROBADO |
| CP-03 | Campos vacios / tipo invalido | Tipo Prestamo | HTTP 400 Bad Request | APROBADO |
| CP-04 | Consulta general | GET /api/movimientos | HTTP 200 OK | APROBADO |
