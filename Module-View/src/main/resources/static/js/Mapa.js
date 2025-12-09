// Crear el mapa y centrarlo en Buenos Aires
var map = L.map('map').setView([-34.6037, -58.3816], 13);

// Agregar capa base de OpenStreetMap
L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
  attribution: '© OpenStreetMap contributors'
}).addTo(map);
