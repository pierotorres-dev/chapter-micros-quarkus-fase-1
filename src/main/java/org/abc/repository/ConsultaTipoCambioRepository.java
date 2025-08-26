package org.abc.repository;

import io.quarkus.hibernate.reactive.panache.PanacheRepository;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import org.abc.model.ConsultaTipoCambio;

import java.time.LocalDateTime;

@ApplicationScoped
public class ConsultaTipoCambioRepository implements PanacheRepository<ConsultaTipoCambio> {

    public Uni<Long> contarConsultasHoy(String dni, LocalDateTime inicio, LocalDateTime fin) {
        return find("dni = ?1 and fechaConsulta between ?2 and ?3", dni, inicio, fin)
                .count();
    }

    public Uni<Void> persistarConsulta(ConsultaTipoCambio consulta) {
        return persist(consulta)
                .replaceWithVoid();
    }
}
