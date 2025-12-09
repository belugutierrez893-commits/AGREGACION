package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.domain.AbstractPersistable;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "hecho")
public class Hecho {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Builder.Default
    @Column(name = "fuente")
    private String fuente = "ESTATICA";

    @Column(name = "titulo")
    private String titulo;
    @Lob
    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

//    @ManyToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "categoria_id", referencedColumnName = "id")
    @Embedded
    private Categoria categoria;

    @Column(name = "latitud")
    private Double latitud;
    @Column(name = "longitud")
    private Double longitud;

    @Column(name = "fecha_hecho")
    private LocalDateTime fechaHecho;

    @Builder.Default
    @Column(name = "eliminado")
    private Boolean eliminado = false; // TODO: tabla de eliminados?

//    @Column(name = "origen")
//    @Enumerated(EnumType.STRING)
//    @Builder.Default
//    private OrigenHecho origen = OrigenHecho.DATASET;

    @Builder.Default
    @Column(name = "created_at")
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    @Builder.Default
    @Column(name = "updated_at")
    private LocalDateTime fechaModificacion = LocalDateTime.now();


    public boolean esEquivalente(Hecho hecho) {
        if (hecho == null) return false;
        return this.equals(hecho);
    }

}
