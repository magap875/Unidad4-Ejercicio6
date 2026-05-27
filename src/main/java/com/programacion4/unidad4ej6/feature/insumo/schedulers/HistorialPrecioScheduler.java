package com.programacion4.unidad4ej6.feature.insumo.schedulers;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IHistorialPrecioService;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class HistorialPrecioScheduler {

    private final IHistorialPrecioService historialPrecioService;

    @Scheduled(cron = "0 0 * * * MON-FRI")
    @CacheEvict(value = {"insumo", "insumos"}, allEntries = true)
    public void actualizarPreciosProgramado() {

        historialPrecioService.actualizarPrecios();

        System.out.println("Tarea programada ejecutada");
    }
}