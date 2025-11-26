package com.ofivirtual.suscripciones_servicio.repository;

import com.ofivirtual.suscripciones_servicio.entity.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanRepository extends JpaRepository<Plan, Long> {
    
}
