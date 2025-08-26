package org.abc.config;

import io.smallrye.config.ConfigMapping;
import io.smallrye.config.WithDefault;

/**
 * Configuration mapping for application settings.
 * Allows for better configuration management and type safety.
 */
@ConfigMapping(prefix = "app.consulta")
public interface ConsultaConfig {
    
    /**
     * Maximum number of consultations allowed per day per user.
     */
    @WithDefault("10")
    int limiteDiario();
    
    /**
     * Timeout for external API calls in seconds.
     */
    @WithDefault("30")
    int timeoutSegundos();
}
