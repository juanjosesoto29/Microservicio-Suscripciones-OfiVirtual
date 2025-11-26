package com.ofivirtual.suscripciones_servicio.controller;

import com.ofivirtual.suscripciones_servicio.dto.SuscripcionDto;
import com.ofivirtual.suscripciones_servicio.entity.Suscripcion;
import com.ofivirtual.suscripciones_servicio.service.SuscripcionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/suscripciones")
@CrossOrigin(origins = "*")
public class SuscripcionController {

    private final SuscripcionService service;

    public SuscripcionController(SuscripcionService service) {
        this.service = service;
    }

    // 🟢 Crear una nueva suscripción
    @PostMapping
    public SuscripcionDto crearSuscripcion(
            @RequestParam Long userId,
            @RequestParam(required = false) Long empresaId,
            @RequestParam Long planId
    ) {
        Suscripcion s = service.crearSuscripcion(userId, empresaId, planId);

        return SuscripcionDto.builder()
                .id(s.getId())
                .userId(s.getUserId())
                .empresaId(s.getEmpresaId())
                .planId(s.getPlan().getId())
                .nombrePlan(s.getPlan().getNombre())
                .fechaInicio(s.getFechaInicio())
                .fechaVencimiento(s.getFechaVencimiento())
                .activa(s.getActiva())
                .build();
    }

    // 🔵 Listar suscripciones por usuario
    @GetMapping("/usuario/{userId}")
    public List<SuscripcionDto> listarPorUsuario(@PathVariable Long userId) {
        return service.listarPorUsuario(userId).stream()
                .map(s -> SuscripcionDto.builder()
                        .id(s.getId())
                        .userId(s.getUserId())
                        .empresaId(s.getEmpresaId())
                        .planId(s.getPlan().getId())
                        .nombrePlan(s.getPlan().getNombre())
                        .fechaInicio(s.getFechaInicio())
                        .fechaVencimiento(s.getFechaVencimiento())
                        .activa(s.getActiva())
                        .build())
                .collect(Collectors.toList());
    }

    // 🟣 Listar todas las suscripciones (admin o debug)
    @GetMapping
    public List<SuscripcionDto> listarTodas() {
        return service.listarTodas().stream()
                .map(s -> SuscripcionDto.builder()
                        .id(s.getId())
                        .userId(s.getUserId())
                        .empresaId(s.getEmpresaId())
                        .planId(s.getPlan().getId())
                        .nombrePlan(s.getPlan().getNombre())
                        .fechaInicio(s.getFechaInicio())
                        .fechaVencimiento(s.getFechaVencimiento())
                        .activa(s.getActiva())
                        .build())
                .collect(Collectors.toList());
    }

    // 🟠 Desactivar una suscripción (por ID)
    @PutMapping("/{id}/desactivar")
    public SuscripcionDto desactivarSuscripcion(@PathVariable Long id) {
        Suscripcion s = service.desactivarSuscripcion(id);
        return SuscripcionDto.builder()
                .id(s.getId())
                .userId(s.getUserId())
                .empresaId(s.getEmpresaId())
                .planId(s.getPlan().getId())
                .nombrePlan(s.getPlan().getNombre())
                .fechaInicio(s.getFechaInicio())
                .fechaVencimiento(s.getFechaVencimiento())
                .activa(s.getActiva())
                .build();
    }
}
