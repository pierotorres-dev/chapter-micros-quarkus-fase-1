package org.abc.service.impl;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.abc.model.ConsultaTipoCambio;
import org.abc.repository.ConsultaTipoCambioRepository;
import org.abc.service.ConsultaRecordService;

import java.time.LocalDateTime;

/**
 * Implementation of ConsultaRecordService.
 * Handles the persistence of consultation records.
 */
@ApplicationScoped
public class ConsultaRecordServiceImpl implements ConsultaRecordService {

    private final ConsultaTipoCambioRepository consultaRepository;

    @Inject
    public ConsultaRecordServiceImpl(ConsultaTipoCambioRepository consultaRepository) {
        this.consultaRepository = consultaRepository;
    }

    @Override
    public Uni<Void> recordConsultation(String dni) {
        ConsultaTipoCambio consulta = new ConsultaTipoCambio();
        consulta.dni = dni;
        consulta.fechaConsulta = LocalDateTime.now();
        return consultaRepository.persistarConsulta(consulta);
    }
}
