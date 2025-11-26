package com.ofivirtual.suscripciones_servicio.repository;

import com.ofivirtual.suscripciones_servicio.entity.Suscripcion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SuscripcionRepository extends JpaRepository<Suscripcion, Long> {
    List<Suscripcion> findByUserId(Long userId);
    List<Suscripcion> findByEmpresaId(Long empresaId);
}
