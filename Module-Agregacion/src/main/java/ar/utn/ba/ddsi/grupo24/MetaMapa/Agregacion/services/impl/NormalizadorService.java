package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.impl;


import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.INormalizadorService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

@Service
public class NormalizadorService implements INormalizadorService {

    private final String rutaArchivo;
    private final Map<String, String> diccionario = new HashMap<>();

    public NormalizadorService(@Value("${normalizador.path-diccionario}") String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public void cargarDiccionario() {
        if (rutaArchivo == null || rutaArchivo.isEmpty()) {
            throw new IllegalStateException("No se ha especificado la ruta del archivo CSV.");
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(rutaArchivo))) {
            diccionario.clear(); // Limpiar diccionario antes de cargar
            String linea;
            boolean primeraLinea = true;

            while ((linea = reader.readLine()) != null) {
                if (primeraLinea) { // Saltar cabecera
                    primeraLinea = false;
                    continue;
                }
                String[] partes = linea.split(",", 2);
                if (partes.length == 2) {
                    diccionario.put(partes[0].trim().toLowerCase(), partes[1].trim());
                }
            }

            System.out.println("Diccionario cargado desde: " + rutaArchivo);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void normalizar(Hecho hecho) {
        if (hecho.getTitulo() != null) {
            hecho.setTitulo(normalizarTexto(hecho.getTitulo()));
        }

        if (hecho.getCategoria() != null) {
            //hecho.setCategoria(normalizarTexto(hecho.getCategoria().getNombre()));
        }
    }

    private String normalizarTexto(String texto) {
        String[] palabras = texto.split("\\s+");
        StringBuilder resultado = new StringBuilder();

        for (String palabra : palabras) {
            String reemplazo = diccionario.getOrDefault(palabra.toLowerCase(), palabra);
            resultado.append(reemplazo).append(" ");
        }

        return resultado.toString().trim();
    }

}
