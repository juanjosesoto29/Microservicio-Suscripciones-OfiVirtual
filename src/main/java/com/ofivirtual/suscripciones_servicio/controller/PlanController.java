package com.ofivirtual.suscripciones_servicio.controller;

import com.ofivirtual.suscripciones_servicio.entity.Plan;
import com.ofivirtual.suscripciones_servicio.service.PlanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/planes")
@CrossOrigin(origins = "*")
public class PlanController {

    private final PlanService service;

    public PlanController(PlanService service) {
        this.service = service;
    }

    // 🔹 Obtener todos los planes
    @GetMapping
    public List<Plan> listar() {
        return service.listarPlanes();
    }

    // 🔹 Crear un nuevo plan
    @PostMapping
    public Plan crear(@RequestBody Plan plan) {
        return service.crearPlan(plan);
    }

    // 🔹 Obtener plan por ID ✅ (nuevo)
    @GetMapping("/{id}")
    public ResponseEntity<Plan> obtenerPorId(@PathVariable Long id) {
        Plan plan = service.obtenerPlanPorId(id);
        if (plan == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(plan);
    }

    // 🔹 Eliminar plan por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminarPlan(id);
        return ResponseEntity.noContent().build();
    }
}
