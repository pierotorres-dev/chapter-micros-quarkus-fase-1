package org.abc.service;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.abc.client.TipoCambioApiClient;
import org.abc.client.TipoCambioResponse;
import org.abc.exception.ConsultationLimitExceededException;
import org.eclipse.microprofile.rest.client.inject.RestClient;

/**
 * Main service for handling tipo cambio consultations.
 * Orchestrates the different business components following SOLID principles.
 */
@ApplicationScoped
public class TipoCambioService {

    private static final String LIMITE_EXCEDIDO_MSG = "Límite de consultas diarias alcanzado";

    private final ConsultaLimitService consultaLimitService;
    private final ConsultaRecordService consultaRecordService;
    private final TipoCambioApiClient tipoCambioApiClient;

    @Inject
    public TipoCambioService(ConsultaLimitService consultaLimitService,
                           ConsultaRecordService consultaRecordService,
                           @RestClient TipoCambioApiClient tipoCambioApiClient) {
        this.consultaLimitService = consultaLimitService;
        this.consultaRecordService = consultaRecordService;
        this.tipoCambioApiClient = tipoCambioApiClient;
    }

    /**
     * Consults the exchange rate for a given DNI.
     * Validates limits, retrieves data, and records the consultation.
     * 
     * @param dni The user's DNI
     * @return Uni<TipoCambioResponse> with the exchange rate data
     */
    public Uni<TipoCambioResponse> consultarTipoCambio(String dni) {
        return validateConsultationLimit(dni)
                .chain(ignored -> obtenerTipoCambioExterno())
                .chain(response -> recordConsultationAndReturnResponse(dni, response));
    }

    private Uni<Void> validateConsultationLimit(String dni) {
        return consultaLimitService.hasExceededDailyLimit(dni)
                .chain(hasExceeded -> {
                    if (hasExceeded) {
                        return Uni.createFrom().failure(
                                new ConsultationLimitExceededException(LIMITE_EXCEDIDO_MSG));
                    }
                    return Uni.createFrom().voidItem();
                });
    }

    private Uni<TipoCambioResponse> obtenerTipoCambioExterno() {
        return tipoCambioApiClient.obtenerTipoCambio();
    }

    private Uni<TipoCambioResponse> recordConsultationAndReturnResponse(String dni, TipoCambioResponse response) {
        return consultaRecordService.recordConsultation(dni)
                .map(ignored -> response);
    }
}
