package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.clientes.HechoInputClienteDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IAgregacionService {
    public List<HechoInputClienteDTO> consumirHechos();
    //public String hechoXid(int idHechoExterno);
    //    public void eliminarHecho(int idHechoExterno);
}
