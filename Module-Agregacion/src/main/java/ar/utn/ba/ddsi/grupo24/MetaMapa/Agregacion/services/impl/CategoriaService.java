package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.impl;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Categoria;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.repositories.ICategoriaRepositoryJPA;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.ICategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoriaService implements ICategoriaService {
    private final ICategoriaRepositoryJPA categoriaRepository;

    @Override
    public List<String> buscarTodas() {
        return categoriaRepository.findAll().stream().map(Categoria::getNombre).collect(Collectors.toList());
    }
}
