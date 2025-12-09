function iniciarValidacionConId(idFormulario) {
    const formulario = document.getElementById(idFormulario);

    document.addEventListener('DOMContentLoaded', function () {
        if (formulario) {
            configurarValidacionFormulario(formulario);
        }

        const alerts = document.querySelectorAll('.alert');
        alerts.forEach(alert => {
            if (alert.classList.contains('alert-success')) {
                setTimeout(() => {
                    const bsAlert = new bootstrap.Alert(alert);
                    bsAlert.close();
                }, 5000);
            }
        });

        var tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
        var tooltipList = tooltipTriggerList.map(function (tooltipTriggerEl) {
            return new bootstrap.Tooltip(tooltipTriggerEl);
        });
    });

    document.addEventListener('keydown', function (e) {
        // Ctrl + S para guardar
        if (e.ctrlKey && e.key === 's') {
            e.preventDefault();
            formulario?.requestSubmit();
        }

        // Ctrl + R para limpiar
        if (e.ctrlKey && e.key === 'r') {
            e.preventDefault();
            limpiarFormulario(formulario);
        }
    });
}

function configurarValidacionFormulario(formulario) {
    const campos = formulario.querySelectorAll('input[required], select[required]');

    campos.forEach(campo => {
        campo.addEventListener('blur', function () {
            validarCampo(this);
        });

        campo.addEventListener('input', function () {
            if (this.classList.contains('is-invalid')) {
                validarCampo(this);
            }
        });
    });

    const checkboxesFuentes = formulario.querySelectorAll('.check-fuente');
    checkboxesFuentes.forEach(check => {
        check.addEventListener('change', function () {
            // Validamos el grupo entero cada vez que se toca uno
            validarCheckboxesFuentes(checkboxesFuentes);
        });
    });

    formulario.addEventListener('submit', function (e) {
        if (!validarFormularioCompleto(formulario)) {
            e.preventDefault();
            mostrarErroresValidacion();
        }
    });
}

function validarCampo(campo) {
    const valor = campo.value.trim();
    let esValido = true;
    let mensajeError = '';

    if (campo.hasAttribute('required') && !valor) {
        esValido = false;
        mensajeError = 'Este campo es obligatorio';
    }

    if (esValido) {
        campo.classList.remove('is-invalid');
        // campo.classList.add('is-valid');
        ocultarMensajeError(campo);
    } else {
        //campo.classList.remove('is-valid');
        campo.classList.add('is-invalid');
        mostrarMensajeError(campo, mensajeError);
    }

    return esValido;
}

function validarFormularioCompleto(formulario) {
    const campos = formulario.querySelectorAll('input[required], select[required]');
    let esValido = true;

    campos.forEach(campo => {
        if (!validarCampo(campo)) {
            esValido = false;
        }
    });

    // Validación de Checkboxes
    const checkboxesFuentes = formulario.querySelectorAll('.check-fuente');

    if(!validarCheckboxesFuentes(checkboxesFuentes)) {
        esValido = false
    }

    return esValido;
}

function validarCheckboxesFuentes(checkboxesFuentes) {
    const algunaSeleccionada = Array.from(checkboxesFuentes).some(chk => chk.checked);
    let esValido = true

    if (!algunaSeleccionada && checkboxesFuentes.length > 0) {
        esValido = false;
    }

    const parent = checkboxesFuentes[0]?.parentNode?.parentNode
    if(parent) {
        if (esValido) {
            parent.classList.remove('is-invalid');
            parent.classList.add('is-valid');
            ocultarMensajeError(parent);
        } else {
            parent.classList.remove('is-valid');
            parent.classList.add('is-invalid');
            mostrarMensajeError(parent, "Debes seleccionar al menos una fuente");
        }
    }

    return esValido
}

function mostrarMensajeError(campo, mensaje) {
    let feedback = campo.parentNode.querySelector('.invalid-feedback');
    if (!feedback) {
        feedback = document.createElement('div');
        feedback.className = 'invalid-feedback';
        campo.parentNode.appendChild(feedback);
    }
    feedback.textContent = mensaje;
    feedback.style.display = 'block'
}

function ocultarMensajeError(campo) {
    const feedback = campo.parentNode.querySelector('.invalid-feedback');
    if (feedback) {
        feedback.remove();
    }
}

function mostrarErroresValidacion() {
    const primerError = document.querySelector('.is-invalid');
    if (primerError) {
        primerError.scrollIntoView({behavior: 'smooth', block: 'center'});
        primerError.focus();
    }

    mostrarNotificacion('Por favor, corrige los errores en el formulario', 'warning');
}


function limpiarFormulario(formulario) {
    if (formulario) {
        formulario.reset();

        const campos = formulario.querySelectorAll('.is-valid, .is-invalid');
        campos.forEach(campo => {
            campo.classList.remove('is-valid', 'is-invalid');
        });

        const mensajesError = formulario.querySelectorAll('.invalid-feedback');
        mensajesError.forEach(mensaje => mensaje.remove());

        mostrarNotificacion('Formulario limpiado', 'info');
    }
}

function mostrarNotificacion(mensaje, tipo = 'info') {
    const toastContainer = document.getElementById('toast-container') || crearToastContainer();

    const toast = document.createElement('div');
    toast.className = `toast align-items-center text-white bg-${tipo} border-0`;
    toast.setAttribute('role', 'alert');
    toast.innerHTML = `
        <div class="d-flex">
            <div class="toast-body">${mensaje}</div>
            <button type="button" class="btn-close btn-close-white me-2 m-auto" data-bs-dismiss="toast"></button>
        </div>
    `;

    toastContainer.appendChild(toast);

    const bsToast = new bootstrap.Toast(toast);
    bsToast.show();

    toast.addEventListener('hidden.bs.toast', () => {
        toast.remove();
    });
}

function crearToastContainer() {
    const container = document.createElement('div');
    container.id = 'toast-container';
    container.className = 'toast-container position-fixed top-0 end-0 p-3';
    container.style.zIndex = '1055';
    document.body.appendChild(container);
    return container;
}
