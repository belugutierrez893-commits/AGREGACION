// ===============================
// MANEJO DE FILE UPLOAD
// ===============================
const uploadBox = document.querySelector('.upload-box');
const inputArchivo = document.querySelector('#input-archivo');

if (uploadBox && inputArchivo) {
    uploadBox.addEventListener('click', () => {
        inputArchivo.click();
    });

    inputArchivo.addEventListener('change', (event) => {
        if (event.target.files.length > 0) {
            alert('¡Archivos seleccionados!');
        }
    });
}
/*document.querySelector('.upload-box').addEventListener('click', () => {
    document.querySelector('#input-archivo').click();
});

document.querySelector('#input-archivo').addEventListener('change', (event) => {
    if (event.target.files.length > 0) {
        alert('¡Archivos seleccionados!');
    }
});*/

// ===============================
// MAPA + MODAL
// ===============================

let marcadorSeleccionado = null;

// ICONO DEL MARCADOR
const iconoSeleccion = L.icon({
    iconUrl: (typeof window.RUTA_ICONO !== 'undefined' && window.RUTA_ICONO) ? window.RUTA_ICONO : '/media/Marcador.png',
    iconSize: [32, 42],
    iconAnchor: [16, 42],
    popupAnchor: [0, -40]
});



// Cuando el fragmento cargue el mapa → habilitamos el click
document.addEventListener("DOMContentLoaded", () => {

    const esperarMapa = setInterval(() => {

        if (window.mapaGlobal) {
            inicializarClickEnMapa();
            clearInterval(esperarMapa);
        }

    }, 150);
});

// ===============================
// CLICK EN EL MAPA = MARCADOR
// ===============================
function inicializarClickEnMapa() {
    window.mapaGlobal.on("click", e => {
        colocarMarcador(e.latlng);
    });
}

// ===============================
// CREAR MARCADOR + GUARDAR COORDENADAS
// ===============================
function colocarMarcador(latlng) {

    if (marcadorSeleccionado)
        window.mapaGlobal.removeLayer(marcadorSeleccionado);

    marcadorSeleccionado = L.marker(latlng, { icon: iconoSeleccion })
        .addTo(window.mapaGlobal);

    const inputLat = document.getElementById("coord-lat");
    const inputLng = document.getElementById("coord-lng");

    if(inputLat) inputLat.value = latlng.lat;
    if(inputLng) inputLng.value = latlng.lng;
}

// ===============================
// CONFIRMAR UBICACIÓN (CIERRA MODAL)
// ===============================
document.addEventListener("DOMContentLoaded", () => {

    const btnConfirmar = document.querySelector(".btn-confirmar-ubicacion");

    btnConfirmar.addEventListener("click", () => {

        const lat = document.getElementById("coord-lat").value;
        const lng = document.getElementById("coord-lng").value;

        if (lat && lng) {
            document.getElementById("input-ubicacion").value = `Lat: ${lat}, Lng: ${lng}`;
        }
        cerrarModal();
    });
});


// ===============================
// Alerta al enviar Hecho
// ===============================

document.addEventListener("DOMContentLoaded", (event) => {
    const botonSubir = document.querySelector(".boton");

    if (botonSubir) {
        botonSubir.addEventListener("click", (event) => {
            const form = event.target.closest("form");

            if (form && form.checkValidity()) {
                alert("Su Hecho ha sido enviado con éxito! ✔️ \n Agradecemos su aporte! ❤️ ");
            }
        });
    }




});

// ABRIR MODAL SIEMPRE Global
function abrirModal() {
    const modal = document.getElementById("ModalMapa");

    modal.classList.remove("hidden");
    modal.classList.add("flex");

    // Ajustar tamaño del mapa (necesario para Leaflet)
    setTimeout(() => {
        if (window.mapaGlobal) {
            window.mapaGlobal.invalidateSize();
        }
    }, 200);
}

function cerrarModal() {
    const modal = document.getElementById("ModalMapa");
    modal.classList.remove("flex");
    modal.classList.add("hidden");
}

    // ===============================
    // Para editarHecho.
    // ===============================

   // ===============================
   // INICIALIZAR MARCADOR EXISTENTE (Editar Hecho)
   // ===============================
  function inicializarMarcadorExistente() {
      if (!window.mapaGlobal) return;

      const latVal = document.getElementById("coord-lat")?.value;
      const lngVal = document.getElementById("coord-lng")?.value;

      const parsed = parseYFixLatLng(latVal, lngVal);
      if (parsed) {
          marcadorSeleccionado = L.marker([parsed.lat, parsed.lng], { icon: iconoSeleccion })
              .addTo(window.mapaGlobal);
          window.mapaGlobal.setView([parsed.lat, parsed.lng], 15);
          // si detectamos que estaban invertidos, actualizamos los inputs para corregirlos
          if (parsed.swapped) {
              document.getElementById("coord-lat").value = parsed.lat;
              document.getElementById("coord-lng").value = parsed.lng;
          }
      }
  }


    // Cuando cargue el mapa de editar o crear
    document.addEventListener("DOMContentLoaded", () => {
        setTimeout(() => inicializarMarcadorExistente(), 300);
    });