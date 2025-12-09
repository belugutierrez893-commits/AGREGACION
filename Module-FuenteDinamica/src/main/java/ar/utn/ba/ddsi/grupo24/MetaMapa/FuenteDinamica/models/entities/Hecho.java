package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.models.entities;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.dto.DtoInputHecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.utils.LocalDateTimeParser;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "hecho")
public class Hecho {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo", nullable = false)
    private String titulo;
    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;
    @Column(name = "categoria")
    private String categoria;

    @ElementCollection
    @CollectionTable(name = "ruta", joinColumns = @JoinColumn(name = "hecho_id"))
    private List<String> rutas;

    @Column(name = "latitud")
    private Double latitud;
    @Column(name = "longitud")
    private Double longitud;

    @Column(name = "fecha_hecho", nullable = false)
    private LocalDateTime fechaHecho;
    @Column(name = "created_at", nullable = false)
    @Builder.Default
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    @Column(name = "updated_at", nullable = false)
    @Builder.Default
    private LocalDateTime fechaUltimaEdicion = LocalDateTime.now();

    @Column(name = "id_usuario_origen")
    private String idUsuarioOrigen;

    @Column(name = "eliminado")
    @Builder.Default
    private Boolean eliminado = false;


    public Hecho updateWith(DtoInputHecho dto) {
        if (dto == null) return this;
        this.titulo = dto.getTitulo();
        this.descripcion = dto.getDescripcion();
        this.categoria = dto.getCategoria();
        this.latitud = dto.getLongitud();
        this.longitud = dto.getLatitud();
        this.fechaHecho = LocalDateTimeParser.parseToArgentina(dto.getFechaHecho());
        this.fechaUltimaEdicion = LocalDateTime.now(); // para llevar control de ediciones
        return this;
    }
}
