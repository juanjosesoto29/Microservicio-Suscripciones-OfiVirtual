package com.ofivirtual.suscripciones_servicio.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SuscripcionDto {
    private Long id;
    private Long userId;
    private Long empresaId;
    private Long planId;
    private String nombrePlan;
    private LocalDate fechaInicio;
    private LocalDate fechaVencimiento;
    private Boolean activa;
}
