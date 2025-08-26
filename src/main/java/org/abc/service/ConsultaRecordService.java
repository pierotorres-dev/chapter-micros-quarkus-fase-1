package org.abc.service;

import io.smallrye.mutiny.Uni;

/**
 * Service interface for recording consultations.
 * Follows the Single Responsibility Principle.
 */
public interface ConsultaRecordService {
    
    /**
     * Records a new consultation for the given DNI.
     * 
     * @param dni The user's DNI
     * @return Uni<Void> indicating completion
     */
    Uni<Void> recordConsultation(String dni);
}
