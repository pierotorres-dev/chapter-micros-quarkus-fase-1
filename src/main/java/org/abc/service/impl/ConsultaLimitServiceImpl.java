package org.abc.service.impl;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.abc.config.ConsultaConfig;
import org.abc.repository.ConsultaTipoCambioRepository;
import org.abc.service.ConsultaLimitService;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Implementation of ConsultaLimitService.
 * Handles the business logic for consultation limits.
 */
@ApplicationScoped
public class ConsultaLimitServiceImpl implements ConsultaLimitService {
    
    private final ConsultaTipoCambioRepository consultaRepository;
    private final ConsultaConfig consultaConfig;

    @Inject
    public ConsultaLimitServiceImpl(ConsultaTipoCambioRepository consultaRepository,
                                  ConsultaConfig consultaConfig) {
        this.consultaRepository = consultaRepository;
        this.consultaConfig = consultaConfig;
    }

    @Override
    public Uni<Boolean> hasExceededDailyLimit(String dni) {
        return getTodayConsultationCount(dni)
                .map(count -> count >= consultaConfig.limiteDiario());
    }

    @Override
    public Uni<Long> getTodayConsultationCount(String dni) {
        LocalDate hoy = LocalDate.now();
        LocalDateTime inicio = hoy.atStartOfDay();
        LocalDateTime fin = hoy.plusDays(1).atStartOfDay();
        
        return consultaRepository.contarConsultasHoy(dni, inicio, fin);
    }
}
