package com.ofivirtual.suscripciones_servicio.service;

import com.ofivirtual.suscripciones_servicio.entity.Plan;
import com.ofivirtual.suscripciones_servicio.entity.Suscripcion;
import com.ofivirtual.suscripciones_servicio.repository.PlanRepository;
import com.ofivirtual.suscripciones_servicio.repository.SuscripcionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@SuppressWarnings("null")
@Service
public class SuscripcionService {
    private final SuscripcionRepository repo;
    private final PlanRepository planRepo;

    public SuscripcionService(SuscripcionRepository repo, PlanRepository planRepo) {
        this.repo = repo;
        this.planRepo = planRepo;
    }

    public Suscripcion crearSuscripcion(Long userId, Long empresaId, Long planId) {
        Plan plan = planRepo.findById(planId)
                .orElseThrow(() -> new RuntimeException("Plan no encontrado"));

        Suscripcion suscripcion = Suscripcion.builder()
                .userId(userId)
                .empresaId(empresaId)
                .plan(plan)
                .fechaInicio(LocalDate.now())
                .fechaVencimiento(LocalDate.now().plusMonths(plan.getDuracionMeses()))
                .activa(true)
                .build();

        return repo.save(suscripcion);
    }

    public List<Suscripcion> listarPorUsuario(Long userId) {
        return repo.findByUserId(userId);
    }

    public List<Suscripcion> listarTodas() {
    return repo.findAll();
}

    public Suscripcion desactivarSuscripcion(Long id) {
    Suscripcion s = repo.findById(id)
            .orElseThrow(() -> new RuntimeException("Suscripción no encontrada"));
    s.setActiva(false);
    return repo.save(s);
}
}
