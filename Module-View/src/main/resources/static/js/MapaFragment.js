// static/js/MapaFragment.js

function inicializarMapa(mapId, hechos, estiloMapa) {
    const map = L.map(mapId).setView([-34.6037, -58.3816], 12);

    //Para intervenirlo en otras páginas con más facilidad.
     window.mapaGlobal = map;

    // Agregar capa base según estiloMapa
    let capaBase = L.tileLayer.provider(estiloMapa).addTo(map);


    /*Marcador*/
/*    const iconoHecho = L.icon({
        iconUrl: '../media/Marcador.png', // tu imagen
    iconSize: [20, 27],       // tamaño
    iconAnchor: [10, 27],     // ancho
    popupAnchor: [0, -25]     // Popup aparece justo encima del ícono
    });*/

    /*Opción más grande*/
    const iconoHecho = L.icon({
    iconUrl: '../media/Marcador.png', // tu imagen
    iconSize: [32, 42],       // tamaño
    iconAnchor: [16, 42],     // ancho
    popupAnchor: [0, -40]     // Popup aparece justo encima del ícono
    });

const bounds = [];

// Agregar marcadores
if (Array.isArray(hechos) && hechos.length > 0) {
    hechos.forEach(h => {
        // Validar que la ubicación exista y sea un número
        if (h.ubicacion && typeof h.ubicacion.latitud === 'number' && typeof h.ubicacion.longitud === 'number') {
            const popup = `
                <div style="text-align:center;">
                    <h5>${h.titulo}</h5>
                    <p>${h.descripcion}</p>
                    <a href="/hecho/${h.id}" class="btn btn-sm btn-primary mt-1" style="color: white;">Ver más</a>
                </div>`;

            const coords = [h.ubicacion.longitud, h.ubicacion.latitud]; // Lo hago asi para simplificar y reutilizar.
            L.marker(coords, {icon: iconoHecho }).addTo(map).bindPopup(popup);

            bounds.push(coords);
        } else {
            console.warn('Hecho sin ubicación válido:', h);
        }
    });
}

     // Ajustar zoom si hay marcadores, sino centrar en BA.
     if (bounds.length > 0) {
         map.fitBounds(bounds);
     } else {
         map.setView([-34.6037, -58.3816], 12); // Default Buenos Aires
     }

        // Botón para cambiar a satelital
        const boton = document.getElementById('cambiarEstilo');
        let estiloActual = estiloMapa;
        boton.addEventListener('click', () => {
            map.removeLayer(capaBase);
            if (estiloActual === 'CartoDB.Voyager') {
                estiloActual = 'Esri.WorldImagery';  // estilo satelital
                boton.innerText = 'Cambiar a Mapa Normal';
            } else {
                estiloActual = 'CartoDB.Voyager';
                boton.innerText = 'Cambiar a Satelital';
            }
            capaBase = L.tileLayer.provider(estiloActual, {
                attribution: '&copy; <a href="https://www.openstreetmap.org/copyright">OSM</a>'
            }).addTo(map);
        });

}