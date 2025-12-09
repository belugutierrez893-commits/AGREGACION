/* ============================
   IMAGEN AMPLIADA (MODAL)
============================ */
document.addEventListener("DOMContentLoaded", () => {

    const modalImg = document.getElementById("ImagenModal");
    const modalContent = document.getElementById("ImagenModalContenido");
    const closeModal = document.querySelector(".Cerrar-Modal");

    const imagenPrincipal = document.querySelector(".Imagen");
    const imagenesGaleria = document.querySelectorAll(".Multimedia-Item img");

    function abrirImagen(src) {
        modalImg.style.display = "flex";
        modalContent.src = src;
    }

    // Imagen principal
    if (imagenPrincipal) {
        imagenPrincipal.addEventListener("click", () => {
            abrirImagen(imagenPrincipal.src);
        });
    }

    // Imágenes del carrusel
    imagenesGaleria.forEach(img => {
        img.addEventListener("click", () => abrirImagen(img.src));
    });

    // Cerrar modal
    closeModal.addEventListener("click", () => {
        modalImg.style.display = "none";
    });

    modalImg.addEventListener("click", (e) => {
        if (e.target === modalImg) modalImg.style.display = "none";
    });
});


/* ============================
   CARRUSEL
============================ */
document.addEventListener("DOMContentLoaded", () => {

    const galeria = document.querySelector(".Multimedia-Galeria");
    const items = document.querySelectorAll(".Multimedia-Item");
    const prevBtn = document.getElementById("prevBtn");
    const nextBtn = document.getElementById("nextBtn");

    // 🚨 Si no hay carrusel, finalizar
    if (!galeria || items.length === 0) return;

    const itemsPorPagina = 4;
    let paginaActual = 0;

    function updateCarousel() {
        const itemWidth = 250;
        const gap = 15;

        const desplazamiento = paginaActual * (itemWidth + gap) * itemsPorPagina;
        galeria.style.transform = `translateX(-${desplazamiento}px)`;
    }

    if (nextBtn) {
        nextBtn.addEventListener("click", () => {
            const totalPaginas = Math.ceil(items.length / itemsPorPagina);
            if (paginaActual < totalPaginas - 1) {
                paginaActual++;
                updateCarousel();
            }
        });
    }

    if (prevBtn) {
        prevBtn.addEventListener("click", () => {
            if (paginaActual > 0) {
                paginaActual--;
                updateCarousel();
            }
        });
    }
});


/* ============================
   MODAL SOLICITUD DE ELIMINACIÓN
============================ */
function abrirModalSolicitud() {
    document.getElementById("ModalSolicitud").style.display = "flex";
}

function cerrarModalSolicitud() {
    document.getElementById("ModalSolicitud").style.display = "none";
}

document.addEventListener("DOMContentLoaded", () => {
    const modalSolicitud = document.getElementById("ModalSolicitud");

    modalSolicitud.addEventListener("click", (e) => {
        if (e.target === modalSolicitud) {
            cerrarModalSolicitud();
        }
    });

    const form = document.getElementById("solicitudForm");
    form.addEventListener("submit", (e) => {
        e.preventDefault();
        alert("Solicitud enviada correctamente ❤️");
        cerrarModalSolicitud();
        form.reset();
    });
});
