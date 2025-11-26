package com.ofivirtual.suscripciones_servicio.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlanDto {
    private Long id;
    private String nombre;
    private String descripcion;
    private Integer duracionMeses;
    private Double precio;
    private Boolean activo;
}
