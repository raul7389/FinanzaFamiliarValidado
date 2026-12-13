package com.finanzafamiliar.validado.controller;
import com.finanzafamiliar.validado.model.Movimiento;
import com.finanzafamiliar.validado.service.MovimientoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/movimientos")
public class MovimientoController {
    private final MovimientoService service;
    public MovimientoController(MovimientoService service) { this.service = service; }
    @GetMapping
    public List<Movimiento> listar(@RequestParam(required = false) String tipo) { return service.listar(tipo); }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Movimiento crear(@Valid @RequestBody Movimiento movimiento) { return service.guardar(movimiento); }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) { service.eliminar(id); }
}