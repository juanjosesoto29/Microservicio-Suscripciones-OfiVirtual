package com.ofivirtual.suscripciones_servicio.config;

import com.ofivirtual.suscripciones_servicio.entity.Plan;
import com.ofivirtual.suscripciones_servicio.repository.PlanRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@SuppressWarnings("null")
public class DataLoader {

    @Bean
    CommandLineRunner initPlanes(PlanRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                System.out.println("Cargando planes iniciales...");

                repo.save(Plan.builder()
                        .nombre("Plan Full OfiVirtual")
                        .descripcion("Incluye domicilio tributario, contabilidad completa y soporte legal integral.")
                        .duracionMeses(12)
                        .precio(0.0) // precio variable, se deja en 0
                        .activo(true)
                        .build());

                repo.save(Plan.builder()
                        .nombre("Plan Oficina Virtual Semestral")
                        .descripcion("Domicilio tributario y recepción de correspondencia por 6 meses.")
                        .duracionMeses(6)
                        .precio(86000.0)
                        .activo(true)
                        .build());

                repo.save(Plan.builder()
                        .nombre("Plan Oficina Virtual Anual")
                        .descripcion("Incluye domicilio tributario, recepción de correspondencia. Precio más conveniente.")
                        .duracionMeses(12)
                        .precio(126000.0)
                        .activo(true)
                        .build());

                repo.save(Plan.builder()
                        .nombre("Plan Contabilidad Mensual")
                        .descripcion("Contabilidad mensual para empresas.")
                        .duracionMeses(1)
                        .precio(40000.0)
                        .activo(true)
                        .build());

                System.out.println("✅ Planes cargados correctamente en la base de datos.");
            } else {
                System.out.println("🔸 Planes ya existentes. No se cargaron nuevos registros.");
            }
        };
    }
}
