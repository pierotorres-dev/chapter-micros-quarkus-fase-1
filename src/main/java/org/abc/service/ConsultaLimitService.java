package org.abc.service;

import io.smallrye.mutiny.Uni;

/**
 * Service interface for managing consultation limits.
 * Follows the Single Responsibility Principle.
 */
public interface ConsultaLimitService {
    
    /**
     * Validates if the user has exceeded the daily consultation limit.
     * 
     * @param dni The user's DNI
     * @return Uni<Boolean> true if limit is exceeded, false otherwise
     */
    Uni<Boolean> hasExceededDailyLimit(String dni);
    
    /**
     * Gets the current number of consultations for today.
     * 
     * @param dni The user's DNI
     * @return Uni<Long> number of consultations today
     */
    Uni<Long> getTodayConsultationCount(String dni);
}
