// Inicializar el mapa de Leaflet
        const map = L.map('map').setView([-34.6037, -58.3816], 12);
        L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
            attribution: '© OpenStreetMap contributors',
            maxZoom: 19
        }).addTo(map);

        let marker = null;
        map.on('click', function(e) {
            const lat = e.latlng.lat.toFixed(6);
            const lng = e.latlng.lng.toFixed(6);
            document.getElementById('lat-input').value = lat;
            document.getElementById('lng-input').value = lng;
            document.getElementById('coords-text').textContent = `Latitud: ${lat}, Longitud: ${lng}`;
            if (marker) {
                marker.setLatLng(e.latlng);
            } else {
                marker = L.marker(e.latlng).addTo(map);
            }
        });

        // Contenido multimedia dinámico
        const multimediaContainer = document.getElementById('multimedia-container');
        const addMultimediaBtn = document.getElementById('add-multimedia');
        const fileInputMultimedia = document.getElementById('file-input-multimedia');
        let multimediaIndex = 0;

        function detectarTipoPorExtension(path) {
            if (!path) return "TEXTO";

            const ext = path.split('.').pop().toLowerCase();

            const fotos = ["jpg", "jpeg", "png", "gif", "bmp", "webp"];
            const videos = ["mp4", "mov", "avi", "mkv", "webm"];
            const audios = ["mp3", "wav", "ogg", "aac", "flac"];
            const textos = ["txt", "md", "json", "csv"];

            if (fotos.includes(ext)) return "FOTO";
            if (videos.includes(ext)) return "VIDEO";
            if (audios.includes(ext)) return "AUDIO";
            if (textos.includes(ext)) return "TEXTO";

            return "TEXTO"; // default
        }

        function crearFilaMultimedia(index, filePath, fileId) {
            const tipoDetectado = detectarTipoPorExtension(filePath);
            const row = document.createElement('div');
            row.className = 'form-row multimedia-row';
            row.innerHTML = `
              <input type="hidden" name="contenidoMultimedia[${index}].id" value="${fileId || ''}" />
              <div class="form-group" hidden=true>
                <label>Path</label>
                <input type="text" name="contenidoMultimedia[${index}].path" placeholder="URL o ruta del contenido" value="${filePath || ''}"/>
              </div>
              <div class="form-group">
                <label>Descripción</label>
                <input type="text" name="contenidoMultimedia[${index}].descripcion" placeholder="Descripción del contenido" />
              </div>
              <div class="form-group">
                <label>Tipo</label>
                <select name="contenidoMultimedia[${index}].tipoContenido">
                  <option value="TEXTO" ${tipoDetectado === 'TEXTO' ? 'selected' : ''}>Texto</option>
                  <option value="VIDEO" ${tipoDetectado === 'VIDEO' ? 'selected' : ''}>Video</option>
                  <option value="AUDIO" ${tipoDetectado === 'AUDIO' ? 'selected' : ''}>Audio</option>
                  <option value="FOTO" ${tipoDetectado === 'FOTO' ? 'selected' : ''}>Foto</option>
                </select>
              </div>
              <div class="form-group multimedia-actions">
                <button type="button" class="btn-remove-multimedia" title="Eliminar contenido">
                  🗑
                </button>
              </div>
            `;
            // agregar listener para eliminar fila
            row.querySelector('.btn-remove-multimedia').addEventListener('click', () => {
              row.remove();
            });
            return row;
        }

        addMultimediaBtn.addEventListener('click', function() {
            // Abrir el selector de archivos del navegador
            fileInputMultimedia.click();
        });

        fileInputMultimedia.addEventListener('change', async function(event) {
            const file = event.target.files[0];
            if (!file) {
                return;
            }

            const formData = new FormData();
            // El nombre del parámetro debe coincidir con @RequestParam("archivo") en fuenteDinamica
            formData.append('archivo', file);

            try {
              const response = await fetch('http://localhost:8081/fuenteDinamica/multimedia', {
                method: 'POST',
                body: formData
              });

              if (!response.ok) {
                alert('Error al subir archivo multimedia');
                fileInputMultimedia.value = '';
                return;
              }

              const dto = await response.json();
              // dto.id y dto.path vienen de Fuente Dinámica (HechoService.subirContenidoMultimedia)
              const logicalPath = dto.path;
              const fileId = dto.id;

              const row = crearFilaMultimedia(multimediaIndex++, logicalPath, fileId);
              multimediaContainer.appendChild(row);

              // Limpiar el input file para permitir volver a elegir el mismo archivo si se desea
              fileInputMultimedia.value = '';
            } catch (error) {
              console.error('Error subiendo multimedia', error);
              alert('Error al subir archivo multimedia');
              fileInputMultimedia.value = '';
            }
        });

        // Botón cancelar (solo UX por ahora)
        document.querySelector('.btn-cancel').addEventListener('click', function() {
            if (confirm('¿Está seguro de que desea cancelar?')) {
                window.location.href = '/';
            }
        });