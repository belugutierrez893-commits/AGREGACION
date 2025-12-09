package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.domain.AbstractPersistable;

@Getter
@NoArgsConstructor
@AllArgsConstructor
//@Entity
//@Table(name = "categoria")
@Embeddable
public class Categoria {
    @Column(name = "nombre_categoria", nullable = false)
    private String nombre;
}
