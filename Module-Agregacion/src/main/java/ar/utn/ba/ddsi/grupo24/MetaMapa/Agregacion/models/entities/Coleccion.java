package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.AlgoritmoDeConsenso.EnumAlgoritmoConsenso;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.criterios.Criterio;
import jakarta.persistence.*;
import lombok.*;


import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
public class Coleccion {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String handle;

    @Column(name = "titulo")
    private String titulo;
    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "coleccion_fuentes",
            joinColumns = @JoinColumn(name = "coleccion_id")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "fuente")

    private List<Fuente> fuentes;

    @Enumerated(EnumType.STRING)
    @Column(name = "algoritmo_de_Consenso")
    private EnumAlgoritmoConsenso algoritmoDeConsenso;

    @ManyToMany(fetch = FetchType.LAZY)
    // son muchos hechos --> un Eager genera mala performance teniendo en cuenta que las colecciones se actualizan seguido
    @JoinTable(
            name = "coleccion_hecho", // tabla intermedia
            joinColumns = @JoinColumn(name = "coleccion_id"),
            inverseJoinColumns = @JoinColumn(name = "hecho_id")
    )
    @Setter(AccessLevel.NONE) // evita que se cree un setter
    private List<Hecho> hechos;

    @ManyToMany(cascade = {CascadeType.DETACH, CascadeType.MERGE, CascadeType.PERSIST, CascadeType.REFRESH},
            fetch = FetchType.EAGER)
    @JoinTable(
            name = "coleccion_criterio",
            joinColumns = @JoinColumn(name = "coleccion_id"),
            inverseJoinColumns = @JoinColumn(name = "criterio_id")
    )
    private List<Criterio> criteriosDePertenencia = new ArrayList<>();

    @Builder.Default
    @Column(name = "eliminado")
    private Boolean eliminado = false;

    public void popularConHechosQueCumplenCriteriosDePertenencia(List<Hecho> hechos) {
        this.hechos = hechos.stream()
                .filter(this::perteneceHecho)
                // El toList que había antes es inmutable y rompe hibernate
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public boolean perteneceHecho(Hecho hecho) {
        // TODO: Faltaría comprobar si está consensuado con el algoritmo de la colección
        return this.fuentes.contains(hecho.getFuente()) &&
                criteriosDePertenencia.stream()
                .allMatch(criterio -> criterio.cumple(hecho));
    }

}
