package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.domain.AbstractPersistable;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "usuarios")
public class Usuario extends AbstractPersistable<Long> {

    @Column(name = "nombre", nullable = false)
    private String nombre; // el nombre era obligatorio para un usuario

    @Column(name = "apellido")
    private String apellido;

    @Column(name = "edad")
    private Integer edad;

}
