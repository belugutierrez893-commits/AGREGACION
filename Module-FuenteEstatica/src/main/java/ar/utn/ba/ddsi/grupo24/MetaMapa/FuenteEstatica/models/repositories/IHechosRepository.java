package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.repositories;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.entities.Hecho;

import java.util.List;

public interface IHechosRepository {
    public Hecho findById(Long id);
    public List<Hecho> findAll();
    public boolean save(Hecho algo);
    public boolean saveAll(List<Hecho> hechos);
    public boolean deleteById(Long id);
}
