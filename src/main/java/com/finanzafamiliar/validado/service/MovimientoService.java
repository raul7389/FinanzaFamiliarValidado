package com.finanzafamiliar.validado.service;
import com.finanzafamiliar.validado.model.Movimiento;
import com.finanzafamiliar.validado.repository.MovimientoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MovimientoService {
    private final MovimientoRepository repository;
    public MovimientoService(MovimientoRepository repository) { this.repository = repository; }
    public List<Movimiento> listar(String tipo) {
        if (tipo == null || tipo.isBlank() || tipo.equalsIgnoreCase("Todos")) return repository.findAll();
        return repository.findByTipoIgnoreCase(tipo);
    }
    public Movimiento guardar(Movimiento movimiento) { return repository.save(movimiento); }
    public void eliminar(Long id) { repository.deleteById(id); }
}