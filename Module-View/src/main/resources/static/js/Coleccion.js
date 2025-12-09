document.addEventListener('DOMContentLoaded', () => {
    // Botones de descripción/lista
    const botonLista = document.getElementById('boton-lista');
    const botonDescripcion = document.getElementById('boton-descripcion');
    const origenes = document.getElementById('origenes');

        botonLista.addEventListener('click', () => {
            document.getElementById('descripcion').style.display = 'none';
            document.getElementById('Lista-Hechos').style.display = 'flex';

            botonDescripcion.classList.remove('Boton');
            botonDescripcion.classList.add('Boton-inactivo');
            botonLista.classList.remove('Boton-inactivo');
            botonLista.classList.add('Boton');

            origenes.style.display = 'none';
        });

        botonDescripcion.addEventListener('click', () => {
            document.getElementById('Lista-Hechos').style.display = 'none';
            document.getElementById('descripcion').style.display = 'flex';

            botonLista.classList.remove('Boton');
            botonLista.classList.add('Boton-inactivo');
            botonDescripcion.classList.remove('Boton-inactivo');
            botonDescripcion.classList.add('Boton');

            origenes.style.display = 'flex';
        });


    // Botones de filtros
    const botonFiltros = document.getElementById('Boton-Filtros');
    const overlayFiltros = document.getElementById('overlay-filtros');
    const filtrar = document.getElementById('filtrar');

    botonFiltros.addEventListener('click', () => overlayFiltros.style.display = 'flex');
    filtrar.addEventListener('click', (e) => {
        e.preventDefault(); // Evitar el comportamiento por defecto si 'filtrar' es un submit button
        filtrarHechos();
        overlayFiltros.style.display = 'none';
    });


    overlayFiltros.addEventListener('click', (e) => {
        if(e.target === overlayFiltros) overlayFiltros.style.display = 'none';
    });

const hechosContainer = document.querySelector('#Lista-Hechos ul');
    let capaMarcadores;

    // Obtención de datos del DOM (necesaria para el filtrado)
    const hechosOriginales = Array.from(document.querySelectorAll('.Hecho')).map(li => ({
        elemento: li,
        categoria: li.dataset.categoria?.toLowerCase() || "",
        fechaAcontecimiento: li.dataset.fechaacontecimiento || "",
        fechaReporte: li.dataset.fechareporte || "",
        ubicacion: li.dataset.ubicacion?.toLowerCase() || "",
        latitud: parseFloat(li.dataset.latitud),
        longitud: parseFloat(li.dataset.longitud),
        titulo: li.querySelector('.titulo-hecho').innerText,
        descripcion: li.querySelector('.descripcion-hecho-texto')?.innerText || "",
        estaConsensuado: li.dataset.estaconsensuado === 'true'
    }));

    // Cargo las categorías al Select.
    function cargarCategoriasEnSelect() {
        const selectCategoria = document.getElementById('categoria');

        // Obtener todas las categorías
        const categorias = hechosOriginales
            .map(h => h.categoria)
            .filter(cat => cat !== "" && cat !== "null" && cat !== undefined)
            .sort(); //La ordeno alfabeticamente, ya sé soy un enfermo, pero lo busque especificamente.

        // Crear un Set para evitar repetidos
        const categoriasUnicas = [...new Set(categorias)];

        // Limpiar el select (evita duplicados tras cambiar colecciones, recomendación de ChatGPT).
        selectCategoria.innerHTML = `<option value="">Categoría</option>`;

        // Agregar cada categoría
        categoriasUnicas.forEach(cat => {
            const option = document.createElement("option");
            option.value = cat;
            option.textContent = cat.charAt(0).toUpperCase() + cat.slice(1);
            selectCategoria.appendChild(option);
        });
    }

    cargarCategoriasEnSelect(); //Lo ejecuto cuando se carga la página.


    // Icono que se usa en todo el JS
    const iconoHecho = L.icon({
        iconUrl: '../media/Marcador.png',
        iconSize: [32, 42],
        iconAnchor: [16, 42],
        popupAnchor: [0, -40]
    });

       // FUNCIÓN CENTRAL PARA CREAR EL MARCADOR Y SU POPUP
     function crearMarcador(hecho) {
         const { latitud, longitud, elemento, titulo, ubicacion, descripcion } = hecho;

         if (isNaN(latitud) || isNaN(longitud)) return null;

         // Obtener el ID del enlace directamente del <li>
         const linkElement = elemento.querySelector('a');
         if (!linkElement) return null; // Debe existir un link

         const linkVerMas = linkElement.href;

         const popupContent = `
             <div style="text-align:center;">
                 <h5>${titulo}</h5>
                 <p>${descripcion || 'Descripción no disponible'}</p>
                 <a href="${linkVerMas}" class="btn btn-sm btn-primary mt-1" style="color: white;">Ver más</a>
             </div>`;

         const marker = L.marker([longitud, latitud], {icon: iconoHecho })
             .bindPopup(popupContent);

         return marker;
     }

    // Funcion que espera hasta que el mapa este inicializado
    function inicializarMapaYMarcadores() {
        if (typeof window.mapaGlobal === 'undefined' || typeof L === 'undefined') {
            setTimeout(inicializarMapaYMarcadores, 100);
            return;
        }

        // 1. Crear nuestra Layer Group
        capaMarcadores = L.layerGroup().addTo(window.mapaGlobal);

        // 2. Dibujar todos los hechos originales por primera vez
        actualizarMapa(hechosOriginales);
    }

    inicializarMapaYMarcadores();


    // Funcion para actualizar el mapa (MUCHO MÁS SIMPLE AHORA)
    function actualizarMapa(filtrados) {
        if (!window.mapaGlobal || !capaMarcadores) {
            console.error("Mapa o capa de marcadores no inicializados.");
            return;
        }

        // 1. Limpiar Marcadores Existentes
        capaMarcadores.clearLayers();

        let bounds = [];

        // 2. Añadir Nuevos Marcadores usando la función auxiliar
        filtrados.forEach(hecho => {
            const marker = crearMarcador(hecho);

            if (marker) {
                capaMarcadores.addLayer(marker);
                // Usamos [LONGITUD, LATITUD] para bounds también.
                bounds.push([hecho.longitud, hecho.latitud]);
            }
        });

        // 3. Recalcular la vista
        if (bounds.length > 0) {
            window.mapaGlobal.fitBounds(bounds, { padding: [50, 50] });
        }
    }

    function filtrarHechos() {
        // 1. OBTENER VALORES DEL FILTRO
        const categoriaSeleccionada = document.getElementById('categoria').value.toLowerCase();
        const curada = document.getElementById('curada').checked;
        const ubicacion = document.getElementById('ubicacion').value.toLowerCase().trim();

        const fechaDesdeA = document.getElementById('fechaAcontecimientoDesde').value;
        const fechaHastaA = document.getElementById('fechaAcontecimientoHasta').value;
        const fechaDesdeR = document.getElementById('fechaReporteDesde').value;
        const fechaHastaR = document.getElementById('fechaReporteHasta').value;

        let filtrados = hechosOriginales;
        if(curada) {
            filtrados = filtrados.filter(h => h.estaConsensuado)
        }

        // 2. APLICAR FILTROS
        // FILTRO POR CATEGORÍA
         if (categoriaSeleccionada) {
             filtrados = filtrados.filter(h => h.categoria.includes(categoriaSeleccionada));
         }

        // FILTRO POR UBICACIÓN
        if (ubicacion) {
            filtrados = filtrados.filter(h => h.ubicacion.includes(ubicacion));
        }

        // FILTRO FECHA ACONTECIMIENTO
        if (fechaDesdeA) {
            filtrados = filtrados.filter(h => h.fechaAcontecimiento >= fechaDesdeA);
        }
        if (fechaHastaA) {
            filtrados = filtrados.filter(h => h.fechaAcontecimiento <= fechaHastaA);
        }

        // FILTRO FECHA REPORTE
        if (fechaDesdeR) {
            filtrados = filtrados.filter(h => h.fechaReporte >= fechaDesdeR);
        }
        if (fechaHastaR) {
            filtrados = filtrados.filter(h => h.fechaReporte <= fechaHastaR);
        }

        // 3. RE-RENDERIZAR LA LISTA (DOM)
        hechosContainer.innerHTML = "";
        filtrados.forEach(h => hechosContainer.appendChild(h.elemento));

        // 4. ¡ACTUALIZAR EL MAPA!
        actualizarMapa(filtrados);
    }

});