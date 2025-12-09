document.addEventListener("DOMContentLoaded", () => {

    const btn = document.getElementById("Opciones");
    const modal = document.getElementById("modal-opciones");
    const overlay = document.getElementById("overlay");
    const cerrar = document.getElementById("cerrar-modal");

    btn.addEventListener("click", () => {
        modal.classList.remove("hidden");
        overlay.classList.remove("hidden");
    });

    overlay.addEventListener("click", () => {
        modal.classList.add("hidden");
        overlay.classList.add("hidden");
    });

    cerrar.addEventListener("click", () => {
        modal.classList.add("hidden");
        overlay.classList.add("hidden");
    });

    //Logica para que aparezcan de a 3 Hechos.
       const hechos = document.querySelectorAll("#hechos .Hecho");
       const btnMasHechos = document.getElementById("btnMasHechos");
       let visiblesHechos = 3; //Cantidad que quiero que aparezca por tanda.

       function mostrarHechos() {
           for (let i = 0; i < visiblesHechos && i < hechos.length; i++) {
               hechos[i].classList.add("visible");
           }
           if (visiblesHechos >= hechos.length && btnMasHechos) {
               btnMasHechos.style.display = "none";
           }
       }

       if (btnMasHechos) {
           btnMasHechos.addEventListener("click", () => {
               visiblesHechos += 3;
               mostrarHechos();
           });
       }
       mostrarHechos();

       // Lo mismo pero con Solicitudes.
       const solicitudes = document.querySelectorAll("#solicitudes .solicitud");
       const btnMasSolicitudes = document.getElementById("btnMasSolicitudes");
       let visiblesSolicitudes = 3; //Cantidad que quiero que aparezca por tanda.

       function mostrarSolicitudes() {
           for (let i = 0; i < visiblesSolicitudes && i < solicitudes.length; i++) {
               solicitudes[i].classList.add("visible");
           }
           if (visiblesSolicitudes >= solicitudes.length && btnMasSolicitudes) {
               btnMasSolicitudes.style.display = "none";
           }
       }

       if (btnMasSolicitudes) {
           btnMasSolicitudes.addEventListener("click", () => {
               visiblesSolicitudes += 3;
               mostrarSolicitudes();
           });
       }
       mostrarSolicitudes();

});
