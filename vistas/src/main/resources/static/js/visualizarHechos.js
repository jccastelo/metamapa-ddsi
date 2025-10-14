                        let seleccionadas = [];

                        const input = document.getElementById("inputEtiqueta");
                        const dropdown = document.getElementById("etiquetasDropdown");
                        const contenedorSeleccionadas = document.getElementById("etiquetasSeleccionadas");

                        function actualizarSeleccionadas() {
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

                        input.addEventListener("focus", mostrarDropdown);
                        input.addEventListener("input", mostrarDropdown);

                        function mostrarDropdown() {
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

                        document.addEventListener("click", (e) => {
                            if (!input.contains(e.target) && !dropdown.contains(e.target) && !contenedorSeleccionadas.contains(e.target)) {
                                dropdown.style.display = "none";
                            }
                        });


        // Variables globales
        let map;
        let markers = [];

        // Wait for the page to fully load
        document.addEventListener('DOMContentLoaded', function() {
            // Check if Leaflet is loaded
            if (typeof L === 'undefined') {
                console.error('Leaflet library failed to load');
                document.getElementById('mi_mapa').innerHTML = '<div style="display: flex; align-items: center; justify-content: center; height: 100%; color: #666;"><p>Error: No se pudo cargar el mapa. Verifica tu conexión a internet.</p></div>';
                return;
            }

            try {
                // Initialize the map
                map = L.map('mi_mapa').setView([-34.60721, -58.42083], 12);

                // Add tile layer
                L.tileLayer('https://tile.openstreetmap.org/{z}/{x}/{y}.png', {
                    attribution: '&copy; <a href="https://www.openstreetmap.org/copyright">OpenStreetMap</a> contributors'
                }).addTo(map);


                if (facts && facts.length > 0) {
                    facts.forEach(fact => {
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
                    });
            }

                console.log('Mapa cargado exitosamente');

            } catch (error) {
                console.error('Error al inicializar el mapa:', error);
                document.getElementById('mi_mapa').innerHTML = '<div style="display: flex; align-items: center; justify-content: center; height: 100%; color: #666;"><p>Error al cargar el mapa: ' + error.message + '</p></div>';
            }
        });

        // Function to focus on a specific point
        function focusOnMap(lat, lng) {
            if (!map) {
                console.log('Mapa aún no cargado, reintentando...');
                setTimeout(() => focusOnMap(lat, lng), 500);
                return;
            }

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

        // Date filters
        document.querySelectorAll('input[type="date"]').forEach(dateInput => {
            dateInput.addEventListener('change', function() {
                console.log('Filtro de fecha:', this.value);
                // Here you would implement date filtering
            });
        });