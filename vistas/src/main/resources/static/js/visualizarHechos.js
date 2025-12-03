// LÓGICA DE ETIQUETAS (opcional, solo si existen los elementos)
let seleccionadas = [];

const input = document.getElementById("inputEtiqueta");
const dropdown = document.getElementById("etiquetasDropdown");
const contenedorSeleccionadas = document.getElementById("etiquetasSeleccionadas");

function actualizarSeleccionadas() {
    if (!contenedorSeleccionadas) return;
    contenedorSeleccionadas.innerHTML = "";
    seleccionadas.forEach(etiqueta => {
        const span = document.createElement("span");
        span.textContent = etiqueta + " ×";
        span.style.padding = "3px 6px";
        span.style.background = "#007bff";
        span.style.color = "white";
        span.style.borderRadius = "3px";
        span.style.cursor = "pointer";
        span.addEventListener("click", () => {
            seleccionadas = seleccionadas.filter(e => e !== etiqueta);
            actualizarSeleccionadas();
        });
        contenedorSeleccionadas.appendChild(span);
    });
}

function mostrarDropdown() {
    if (!input || !dropdown || typeof etiquetas === 'undefined') return;
    const filtro = input.value.toLowerCase();
    dropdown.innerHTML = "";
    etiquetas
        .filter(e => !seleccionadas.includes(e) && e.toLowerCase().includes(filtro))
        .forEach(etiqueta => {
            const div = document.createElement("div");
            div.textContent = etiqueta;
            div.style.padding = "5px";
            div.style.cursor = "pointer";
            div.addEventListener("click", () => {
                seleccionadas.push(etiqueta);
                actualizarSeleccionadas();
                input.value = "";
                dropdown.style.display = "none";
            });
            dropdown.appendChild(div);
        });
    if (dropdown.childElementCount > 0) {
        dropdown.style.display = "block";
        const rect = input.getBoundingClientRect();
        dropdown.style.top = rect.bottom + window.scrollY + "px";
        dropdown.style.left = rect.left + window.scrollX + "px";
        dropdown.style.width = rect.width + "px";
    } else {
        dropdown.style.display = "none";
    }
}

if (input && dropdown) {
    input.addEventListener("focus", mostrarDropdown);
    input.addEventListener("input", mostrarDropdown);

    document.addEventListener("click", (e) => {
        if (!input.contains(e.target) && !dropdown.contains(e.target) && (!contenedorSeleccionadas || !contenedorSeleccionadas.contains(e.target))) {
            dropdown.style.display = "none";
        }
    });
}

// ================= MAPA LEAFLET =================
// Variables globales
let map;
let markers = [];

// Función para inicializar el mapa
function initMap() {
    // Verificar que Leaflet esté cargado
    if (typeof L === 'undefined') {
        console.error('Leaflet library failed to load');
        const mapaDiv = document.getElementById('mi_mapa');
        if (mapaDiv) {
            mapaDiv.innerHTML = '<div style="display: flex; align-items: center; justify-content: center; height: 100%; color: #666;"><p>Error: No se pudo cargar el mapa. Verifica tu conexión a internet.</p></div>';
        }
        return;
    }

    try {
        // Inicializar mapa
        map = L.map('mi_mapa').setView([-34.60721, -58.42083], 12);

        // Capa base
        L.tileLayer('https://tile.openstreetmap.org/{z}/{x}/{y}.png', {
            attribution: '&copy; <a href="https://www.openstreetmap.org/copyright">OpenStreetMap</a> contributors'
        }).addTo(map);

        // Agregar marcadores si hay hechos
        if (typeof facts !== 'undefined' && facts && facts.length > 0) {
            facts.forEach(fact => {
                if (fact && fact.latitud != null && fact.longitud != null) {
                    const marker = L.marker([fact.latitud, fact.longitud])
                        .addTo(map)
                        .bindPopup(`
                            <div class="custom-popup">
                                <h4>${fact.titulo}</h4>
                                <p><strong>Descripción:</strong> ${fact.descripcion}</p>
                                <p><strong>Categoría:</strong> ${fact.categoria}</p>
                                <p><strong>Fecha:</strong> ${fact.fechaAcontecimiento}</p>
                            </div>
                        `);
                    markers.push(marker);
                }
            });
        }

        console.log('Mapa cargado exitosamente');

    } catch (error) {
        console.error('Error al inicializar el mapa:', error);
        const mapaDiv = document.getElementById('mi_mapa');
        if (mapaDiv) {
            mapaDiv.innerHTML = '<div style="display: flex; align-items: center; justify-content: center; height: 100%; color: #666;"><p>Error al cargar el mapa: ' + error.message + '</p></div>';
        }
    }
}

// Function to focus on a specific point
function focusOnMap(lat, lng) {
    if (!map) {
        console.log('Mapa aún no cargado, reintentando...');
        setTimeout(() => focusOnMap(lat, lng), 500);
        return;
    }

    // Desplazar la página hacia arriba del todo
    window.scrollTo({
        top: 0,
        behavior: 'smooth'
    });

    map.setView([lat, lng], 16);

    // Find and open the corresponding marker popup
    const marker = markers.find(m => {
        const pos = m.getLatLng();
        return Math.abs(pos.lat - lat) < 0.001 && Math.abs(pos.lng - lng) < 0.001;
    });

    if (marker) {
        marker.openPopup();
    }
}

// Filter section collapse functionality
document.querySelectorAll('.filter-section h3').forEach(header => {
    header.addEventListener('click', function() {
        const section = this.parentElement;
        section.classList.toggle('collapsed');
    });
});

// Search functionality (optional elements)
const searchInput = document.querySelector('.search-input');
if (searchInput) {
    searchInput.addEventListener('keypress', function(e) {
        if (e.key === 'Enter') {
            console.log('Búsqueda:', this.value);
            alert('Búsqueda: ' + this.value);
        }
    });
}

const searchIcon = document.querySelector('.search-icon');
if (searchIcon) {
    searchIcon.addEventListener('click', function() {
        const searchValue = searchInput ? searchInput.value : '';
        console.log('Búsqueda:', searchValue);
        alert('Búsqueda: ' + searchValue);
    });
}

// Filter functionality
document.querySelectorAll('input[type="checkbox"]').forEach(checkbox => {
    checkbox.addEventListener('change', function() {
        console.log(`Filtro ${this.id}: ${this.checked ? 'activado' : 'desactivado'}`);
        // Here you would implement actual filtering logic
    });
});

document.querySelectorAll('.form-select').forEach(select => {
    select.addEventListener('change', function() {
        console.log(`Filtro ${this.id || this.name}: ${this.value}`);
        // Here you would implement actual filtering logic
    });
});

// Keyword search
const keywordInput = document.querySelector('input[placeholder="Buscar palabra clave..."]');
if (keywordInput) {
    keywordInput.addEventListener('input', function() {
        console.log('Búsqueda por palabra clave:', this.value);
        // Here you would implement keyword filtering
    });
}

// ================= PAGINACIÓN =================
// Función para limpiar filtros
function limpiarFiltros() {
    // Obtener la colección seleccionada
    const coleccionSelect = document.getElementById('colecciones');
    const coleccionId = coleccionSelect ? coleccionSelect.value : null;

    // Obtener el modo de navegación seleccionado
    const modoNavegacionRadios = document.querySelectorAll('input[name="modoNavegacion"]:checked');
    const modoNavegacion = modoNavegacionRadios.length > 0 ? modoNavegacionRadios[0].value : null;

    if (!coleccionId) {
        alert('Por favor, selecciona una colección primero');
        return;
    }

    // Construir URL solo con colección y modo de navegación
    let url = '/visualizarHechos?coleccionId=' + encodeURIComponent(coleccionId);
    if (modoNavegacion) {
        url += '&modoNavegacion=' + encodeURIComponent(modoNavegacion);
    }

    // Navegar a la URL sin filtros
    window.location.href = url;
}

// Función para navegar a una página específica
function navigateToPage(pageNumber) {
    const pageInput = document.getElementById('page');
    const totalPages = parseInt(document.getElementById('totalPages').value);

    // Validar que la página esté en el rango válido
    if (pageNumber >= 0 && pageNumber < totalPages) {
        pageInput.value = pageNumber;
        document.getElementById('my-form').submit();
    }
}

// Función para navegar considerando si hay filtros o no
function navigateToPageWithFilters(pageNumber) {
    const pageInput = document.getElementById('page');
    const conFiltros = document.getElementById('conFiltros').value === 'true';

    if (conFiltros) {
        // Con filtros: Permitir navegar sin restricciones (el backend detectará si nos pasamos)
        if (pageNumber >= 0) {
            pageInput.value = pageNumber;
            document.getElementById('my-form').submit();
        }
    } else {
        // Sin filtros: Validar normalmente
        navigateToPage(pageNumber);
    }
}

// Generar los números de página dinámicamente
function generatePaginationNumbers() {
    const paginationNumbers = document.getElementById('paginationNumbers');
    if (!paginationNumbers) return;

    const currentPage = parseInt(document.getElementById('page').value);
    const totalPages = parseInt(document.getElementById('totalPages').value);
    const conFiltros = document.getElementById('conFiltros').value === 'true';
    const esUltimaPaginaConFiltros = document.getElementById('esUltimaPaginaConFiltros').value === 'true';

    paginationNumbers.innerHTML = '';

    // Si estamos en la última página con filtros, solo mostrar hasta la página actual
    let maxPageToShow = totalPages - 1;
    if (conFiltros && esUltimaPaginaConFiltros) {
        maxPageToShow = currentPage; // No mostrar páginas posteriores
    }

    // Calcular el rango de páginas a mostrar
    let startPage = Math.max(0, currentPage - 2);
    let endPage = Math.min(maxPageToShow, currentPage + 2);

    // Ajustar para siempre mostrar hasta 5 páginas cuando sea posible
    if (endPage - startPage < 4 && !esUltimaPaginaConFiltros) {
        if (startPage === 0) {
            endPage = Math.min(maxPageToShow, startPage + 4);
        } else if (endPage === maxPageToShow) {
            startPage = Math.max(0, endPage - 4);
        }
    }

    // Siempre mostrar la primera página
    if (startPage > 0) {
        const firstBtn = createPageButton(0, currentPage);
        paginationNumbers.appendChild(firstBtn);

        // Mostrar "..." si hay páginas ocultas
        if (startPage > 1) {
            const dots = document.createElement('span');
            dots.className = 'pagination-dots';
            dots.textContent = '...';
            paginationNumbers.appendChild(dots);
        }
    }

    // Mostrar páginas en el rango
    for (let i = startPage; i <= endPage; i++) {
        const pageBtn = createPageButton(i, currentPage);
        paginationNumbers.appendChild(pageBtn);
    }

    // Mostrar "..." y última página si hay más páginas
    // PERO: Si es la última página con filtros, no mostrar nada más
    if (!esUltimaPaginaConFiltros && endPage < maxPageToShow) {
        if (endPage < maxPageToShow - 1) {
            const dots = document.createElement('span');
            dots.className = 'pagination-dots';
            dots.textContent = '...';
            paginationNumbers.appendChild(dots);
        }

        const lastBtn = createPageButton(maxPageToShow, currentPage);
        paginationNumbers.appendChild(lastBtn);
    }
}

// Crear botón de página
function createPageButton(pageNumber, currentPage) {
    const button = document.createElement('button');
    button.className = 'pagination-btn pagination-btn-number';
    button.type = 'button';
    button.textContent = pageNumber + 1;
    button.setAttribute('form', 'my-form');

    if (pageNumber === currentPage) {
        button.classList.add('active');
        button.disabled = true;
    }

    button.onclick = function() {
        navigateToPageWithFilters(pageNumber);
    };

    return button;
}

// ================= INICIALIZACIÓN =================
// Esperar a que el DOM esté completamente cargado
document.addEventListener('DOMContentLoaded', function() {
    // Inicializar el mapa
    initMap();

    // Generar paginación (con un pequeño delay para asegurar que el DOM esté listo)
    setTimeout(generatePaginationNumbers, 100);

    // Configurar validación de fechas
    setupDateValidation();

    console.log('Aplicación inicializada correctamente');
});

// ================= VALIDACIÓN DE FECHAS =================
function setupDateValidation() {
    const fechaDesde = document.querySelector('input[name="fechaAcontecimientoDesde"]');
    const fechaHasta = document.querySelector('input[name="fechaAcontecimientoHasta"]');

    if (!fechaDesde || !fechaHasta) return;

    // Validar cuando cambia la fecha "Desde"
    fechaDesde.addEventListener('change', function() {
        if (this.value && fechaHasta.value) {
            if (this.value > fechaHasta.value) {
                alert('La fecha "Desde" no puede ser mayor que la fecha "Hasta"');
                this.value = ''; // Limpiar el campo
            }
        }
        // Actualizar el mínimo permitido para "Hasta"
        if (this.value) {
            fechaHasta.min = this.value;
        } else {
            fechaHasta.removeAttribute('min');
        }
    });

    // Validar cuando cambia la fecha "Hasta"
    fechaHasta.addEventListener('change', function() {
        if (this.value && fechaDesde.value) {
            if (this.value < fechaDesde.value) {
                alert('La fecha "Hasta" no puede ser menor que la fecha "Desde"');
                this.value = ''; // Limpiar el campo
            }
        }
        // Actualizar el máximo permitido para "Desde"
        if (this.value) {
            fechaDesde.max = this.value;
        } else {
            fechaDesde.removeAttribute('max');
        }
    });

    // Aplicar restricciones iniciales si ya hay valores
    if (fechaDesde.value) {
        fechaHasta.min = fechaDesde.value;
    }
    if (fechaHasta.value) {
        fechaDesde.max = fechaHasta.value;
    }
}

// Date filters
document.querySelectorAll('input[type="date"]').forEach(dateInput => {
    dateInput.addEventListener('change', function() {
        console.log('Filtro de fecha:', this.value);
        // Here you would implement date filtering
    });
});
