package org.abc.model;

import io.quarkus.hibernate.reactive.panache.PanacheEntity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "consulta_tipo_cambio")
public class ConsultaTipoCambio extends PanacheEntity {

    @Column(nullable = false)
    public String dni;

    @Column(nullable = false)
    public LocalDateTime fechaConsulta;
}
