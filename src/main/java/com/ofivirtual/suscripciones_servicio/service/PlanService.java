package com.ofivirtual.suscripciones_servicio.service;

import com.ofivirtual.suscripciones_servicio.entity.Plan;
import com.ofivirtual.suscripciones_servicio.repository.PlanRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@SuppressWarnings("null")
@Service
public class PlanService {
    private final PlanRepository repo;

    public PlanService(PlanRepository repo) {
        this.repo = repo;
    }

    public List<Plan> listarPlanes() {
        return repo.findAll();
    }

    public Plan obtenerPlanPorId(Long id) {
    return repo.findById(id).orElse(null);
}

    public Plan crearPlan(Plan plan) {
        return repo.save(plan);
    }

    public void eliminarPlan(Long id) {
    repo.deleteById(id);
}
}
