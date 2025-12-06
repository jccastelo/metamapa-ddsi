// Inicializar mapa con coordenadas del hecho
    const map = L.map('map').setView([initialLat, initialLng], 12);
    L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
        attribution: '© OpenStreetMap contributors',
        maxZoom: 19
    }).addTo(map);

    let marker = L.marker([initialLat, initialLng]).addTo(map);
    document.getElementById('lat-input').value = initialLat.toFixed(6);
    document.getElementById('lng-input').value = initialLng.toFixed(6);
    document.getElementById('coords-text').textContent = `Latitud: ${initialLat.toFixed(6)}, Longitud: ${initialLng.toFixed(6)}`;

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

    // Multimedia existente + nueva
    const multimediaContainer = document.getElementById('multimedia-container');
    const addMultimediaBtn = document.getElementById('add-multimedia');
    const fileInputMultimedia = document.getElementById('file-input-multimedia');

    let multimediaIndex = multimediaContainer.querySelectorAll('.multimedia-row').length;

    document.querySelectorAll('.multimedia-row .btn-remove-multimedia')
      .forEach((btn, idx) => {
          btn.addEventListener('click', () => {
              const row = btn.closest('.multimedia-row');

              const eliminadoInput =
                row.querySelector('input[name$=".eliminado"]');

              if (eliminadoInput) {
                  eliminadoInput.value = "true";
              }
              row.style.display = "none";
          });
      });

    function crearFilaMultimedia(index, filePath, fileId) {
        const row = document.createElement('div');
        row.className = 'form-row multimedia-row';
        row.innerHTML = `
          <input type="hidden" name="contenidoMultimedia[${index}].id" value="${fileId || ''}" />
          <input type="hidden" name="contenidoMultimedia[${index}].path" placeholder="URL o ruta del contenido" value="${filePath || ''}" />
          <input type="hidden" name="contenidoMultimedia[${index}].eliminado" value="false" />
          <div class="form-group">
            <label>Descripción</label>
            <input type="text" name="contenidoMultimedia[${index}].descripcion" placeholder="Descripción del contenido" />
          </div>
          <div class="form-group">
            <label>Tipo</label>
            <select name="contenidoMultimedia[${index}].tipoContenido">
              <option value="TEXTO">Texto</option>
              <option value="VIDEO">Video</option>
              <option value="AUDIO">Audio</option>
              <option value="FOTO">Foto</option>
            </select>
          </div>
          <div class="form-group multimedia-actions">
            <button type="button" class="btn-remove-multimedia" title="Eliminar contenido">
              🗑
            </button>
          </div>
        `;
        row.querySelector('.btn-remove-multimedia').addEventListener('click', () => {
            const eliminadoInput = row.querySelector('input[name$=".eliminado"]');
            eliminadoInput.value = "true";
            row.style.display = "none";
        });
        return row;
    }

    addMultimediaBtn.addEventListener('click', function() {
        fileInputMultimedia.click();
    });

    fileInputMultimedia.addEventListener('change', async function(event) {
        const file = event.target.files[0];
        if (!file) {
            return;
        }

        const formData = new FormData();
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
          const logicalPath = dto.path;
          const fileId = dto.id;

          const row = crearFilaMultimedia(multimediaIndex++, logicalPath, fileId);
          multimediaContainer.appendChild(row);

          fileInputMultimedia.value = '';
        } catch (error) {
          console.error('Error subiendo multimedia', error);
          alert('Error al subir archivo multimedia');
          fileInputMultimedia.value = '';
        }
    });