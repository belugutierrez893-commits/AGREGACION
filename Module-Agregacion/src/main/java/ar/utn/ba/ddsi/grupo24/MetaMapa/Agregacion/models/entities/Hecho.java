package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.AlgoritmoDeConsenso.EnumAlgoritmoConsenso;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity @Table(name = "hecho")
public class Hecho {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_externo")
    private Long idExterno; //aca va el id que viene de los modulos
    @Enumerated(EnumType.STRING)
    @Column(name = "fuente")
    private Fuente fuente;

    @Column(name = "titulo")
    private String titulo;
    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "id_categoria", referencedColumnName = "id")
    private Categoria categoria;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "hecho_multimedia",
            joinColumns = @JoinColumn(name = "hecho_id"))
    @Column(name = "multimedia_path")
    private List<String> multimedias = new ArrayList<>();

    @Column(name = "latitud")
    private Double latitud;
    @Column(name = "longitud")
    private Double longitud;

    @Column(name = "fecha_suceso")
    private LocalDateTime fechaSuceso;
    @Column(name = "fecha_carga")
    private LocalDateTime fechaCarga;
    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;

    @Builder.Default
    @Column(name = "eliminado")
    private Boolean eliminado = false;

    @Column(name = "usuario_origen_id")
    private String id_usuarioOrigen; // CUIDADO: SPECIFICACTION DEPENDE DE ESTE NOMBRE EXACTO
    @Column(name = "origen")
    private String origen;
    @Column(name = "origen_api_nombre")
    private String origenApiNombre; // solo para proxy

    @Enumerated(EnumType.STRING)
    @ElementCollection(fetch = FetchType.EAGER) // TODO: ver si está bien esto
    @CollectionTable(name = "hecho_algoritmos_que_consensuaron", joinColumns = @JoinColumn(name = "hecho_id", referencedColumnName = "id"))
    Set<EnumAlgoritmoConsenso> algoritmosQueConsensuaron = new HashSet<>();

    public void agregarAlgoritmoQueLoConsensua(EnumAlgoritmoConsenso algoritmo) {
        this.algoritmosQueConsensuaron.add(algoritmo);
    }

    public void vaciarAlgoritmosConsensuados() {
        this.algoritmosQueConsensuaron.clear();
    }

    public boolean estaConsensudadoPor(EnumAlgoritmoConsenso algoritmo) {
        if(algoritmo == null) return true;
        return this.algoritmosQueConsensuaron.contains(algoritmo);
    }

    public boolean esIgualAOtro( Hecho otroHecho) {
        return this.getTitulo().equals(otroHecho.getTitulo())
                && this.getDescripcion().equals(otroHecho.getDescripcion())
                && !this.getFuente().equals(otroHecho.getFuente());
    }
}
