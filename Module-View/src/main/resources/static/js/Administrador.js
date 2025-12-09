function initCarrusel(prevId, nextId, sliderSelector, itemSelector, visibleCount = 3) {
    const prevButton = document.getElementById(prevId);
    const nextButton = document.getElementById(nextId);
    const collectionSlider = document.querySelector(sliderSelector);
    const collectionItems = document.querySelectorAll(itemSelector);
    const collectionWidth = getItemFullWidth(collectionItems[0]);
    const maxSlide = collectionItems.length - visibleCount;
    let currentSlide = 0;

    function updateSliderPosition() {
        collectionSlider.style.transition = "transform 0.5s ease";
        collectionSlider.style.transform = `translateX(-${currentSlide * collectionWidth}px)`;
    }

    prevButton.addEventListener("click", () => {
        if (currentSlide > 0) {
            currentSlide--;
            updateSliderPosition();
        }
    });

    nextButton.addEventListener("click", () => {
        if (currentSlide < maxSlide) {
            currentSlide++;
            updateSliderPosition();
        }
    });
}

initCarrusel("prevButtonColecciones", "nextButtonColecciones", ".collection-slider-col", ".collection-col");
initCarrusel("prevButtonSoli", "nextButtonSoli", ".collection-slider-soli", ".collection-soli");
initCarrusel("prevButtonHechos", "nextButtonHechos", ".collection-slider-hechos", ".collection-hechos");

function getItemFullWidth(item) {
    const style = window.getComputedStyle(item);
    const marginRight = parseFloat(style.marginRight);
    const marginLeft = parseFloat(style.marginLeft);
    const width = item.getBoundingClientRect().width;
    return width + marginLeft + marginRight;
}

document.getElementById("btnSubirCsv").addEventListener("click", () => {
    document.getElementById("inputCsv").click();
});

document.getElementById("inputCsv").addEventListener("change", async (event) => {
    const file = event.target.files[0];
    if (!file) return;

    const formData = new FormData();
    formData.append("archivo", file);

    try {
        const response = await fetch(fuenteEstaticaUrl + "/archivos", {
            method: "POST",
            body: formData
        });

        if (response.ok) {
            alert("📌 Archivo subido y procesado correctamente");
            location.reload(); // opcional: para mostrar nuevos hechos
        } else {
            alert("⚠️ Error al subir el archivo");
        }
    } catch (e) {
        console.error(e);
        alert("❌ Error inesperado al subir el archivo");
    }
});
