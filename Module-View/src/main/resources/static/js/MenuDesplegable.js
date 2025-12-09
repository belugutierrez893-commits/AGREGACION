function toggleMenu(button) {

    const container = button.closest('.Menu-Container');
    container.classList.toggle('Activado');

    // Cerrar si se hace clic fuera
    document.addEventListener('click', function cerrarMenu(e) {
        if (!container.contains(e.target)) {
            container.classList.remove('Activado');
            document.removeEventListener('click', cerrarMenu);
        }
    });
}