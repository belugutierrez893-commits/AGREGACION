package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.repositories.impl;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.entities.Hecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.repositories.IHechosRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository // para que springboot pueda encontrarlo cuando tenga que realizar la inyección de dependencia en la capa Service
public class HechosRepository implements IHechosRepository {
    private final List<Hecho> hechos;

    HechosRepository() {
        this.hechos = new ArrayList<>();
    }

    @Override
    public Hecho findById(Long id) {
        return this.hechos.stream().filter(hecho -> hecho.getId() == id).findFirst().orElse(null);
    }

    @Override
    public List<Hecho> findAll() {
        return this.hechos;
    }

    @Override
    public boolean save(Hecho nuevoHecho) {
        Hecho lastHecho = this.getLastHecho();
//        if (lastHecho == null) {
//            nuevoHecho.setId(0);
//        } else {
//            nuevoHecho.setId(lastHecho.getId() + 1);
//        }
        return this.hechos.add(nuevoHecho);
    }

    @Override
    public boolean saveAll(List<Hecho> hechos) {
        return hechos.stream().map(this::save).allMatch(a -> true);
    }

    @Override
    public boolean deleteById(Long id) {
        return this.hechos.removeIf(hecho -> hecho.getId() == id);
    }

    private Hecho getLastHecho() {
        return this.hechos.isEmpty() ? null : this.hechos.get(this.hechos.size() - 1);
    }

}
