package org.abc.resource;

import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.validation.constraints.NotBlank;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.abc.service.TipoCambioService;

/**
 * REST Resource for handling tipo cambio consultations.
 * Follows reactive programming patterns and proper error handling.
 */
@Path("/tipo-cambio")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TipoCambioResource {

    private final TipoCambioService tipoCambioService;

    @Inject
    public TipoCambioResource(TipoCambioService tipoCambioService) {
        this.tipoCambioService = tipoCambioService;
    }

    /**
     * Endpoint to consult exchange rate.
     * 
     * @param dni The user's DNI (required)
     * @return Uni<Response> with the exchange rate data or error
     */
    @GET
    public Uni<Response> consultarTipoCambio(
            @QueryParam("dni") @NotBlank(message = "El DNI es obligatorio") String dni) {
        
        return tipoCambioService.consultarTipoCambio(dni)
                .map(response -> Response.ok(response).build());
    }
}
