package com.finanzafamiliar.validado.repository;

import com.finanzafamiliar.validado.model.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/** Repositorio JPA para movimientos financieros. */
public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {
    List<Movimiento> findByTipoIgnoreCase(String tipo);
}