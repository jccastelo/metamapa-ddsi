/**
 * MetaMapa - Sistema de Mapeo Colaborativo
 * Funcionalidad JavaScript Principal
 */

class MetaMapa {
    constructor() {
        this.currentSection = 'visualizar';
        this.currentUser = null;
        this.facts = [];
        this.tags = [];
        this.isLoggedIn = false;
        this.currentNavigationMode = null;
        this.requestForms = {};
        
        this.init();
    }

    init() {
        this.setupEventListeners();
        this.loadMockData();
        this.initializeMap();
    }

    setupEventListeners() {
        // Navegación principal
        document.querySelectorAll('.nav-btn').forEach(btn => {
            btn.addEventListener('click', (e) => {
                this.switchSection(e.target.closest('.nav-btn').dataset.section);
            });
            // Navegación por modos
        document.querySelectorAll('.nav-option').forEach(option => {
            option.addEventListener('click', (e) => {
            const mode = e.target.closest('.nav-option').dataset.mode;
             this.selectNavigationMode(mode);
    });
    // Solicitudes de modificación/eliminación
        document.querySelectorAll('.request-card').forEach(card => {
        card.addEventListener('click', (e) => {
         const requestType = e.target.closest('.request-card').dataset.request;
            this.showRequestForm(requestType);
     });
    });
    // Formularios de solicitudes
    document.addEventListener('submit', (e) => {
         if (e.target.closest('#modificationForm')) {
             e.preventDefault();
              this.submitModificationRequest(e.target);
        } else if (e.target.closest('#deletionForm')) {
             e.preventDefault();
            this.submitDeletionRequest(e.target);
    }
    });

// Toggles de vista en resultados
    document.querySelectorAll('.toggle-btn').forEach(btn => {
         btn.addEventListener('click', (e) => {
             this.toggleResultsView(e.target);
        });
    });

// Manejo de formularios de autenticación
    document.addEventListener('submit', (e) => {
         if (e.target.closest('#login form')) {
             e.preventDefault();
            this.handleLogin(e.target);
         } else if (e.target.closest('#register form')) {
              e.preventDefault();
             this.handleRegister(e.target);
         }
    });
});
        });

        // Botones de autenticación
        document.getElementById('loginBtn').addEventListener('click', () => {
            this.showModal('loginModal');
        });

        document.getElementById('registerBtn').addEventListener('click', () => {
            this.showModal('registerModal');
        });

        // Búsqueda
        document.querySelector('.search-btn').addEventListener('click', () => {
            this.performSearch();
        });

        document.querySelector('.search-input').addEventListener('keypress', (e) => {
            if (e.key === 'Enter') {
                this.performSearch();
            }
        });

        // Filtros
        document.querySelectorAll('.filter-select').forEach(select => {
            select.addEventListener('change', () => {
                this.applyFilters();
            });
        });

        // Filtros avanzados
        document.getElementById('advancedFilters').addEventListener('click', () => {
            this.showAdvancedFilters();
        });

        // Opciones de contribución
        document.querySelectorAll('.option-card').forEach(card => {
            card.addEventListener('click', (e) => {
                const type = e.target.closest('.option-card').dataset.type;
                this.showContributionForm(type);
            });
        });

        // Formularios
        this.setupFormHandlers();

        // Modales
        this.setupModalHandlers();

        // Subida de archivos
        this.setupFileUpload();

        // Tags input
        this.setupTagsInput();
    }

    switchSection(sectionName) {
        // Ocultar todas las secciones
        document.querySelectorAll('.main-section').forEach(section => {
            section.classList.remove('active');
        });

        // Mostrar la sección seleccionada
        document.getElementById(sectionName).classList.add('active');

        // Actualizar navegación
        document.querySelectorAll('.nav-btn').forEach(btn => {
            btn.classList.remove('active');
        });
        document.querySelector(`[data-section="${sectionName}"]`).classList.add('active');

        this.currentSection = sectionName;

        // Ejecutar funciones específicas de cada sección
        switch(sectionName) {
            case 'visualizar':
                this.refreshMap();
                break;
            case 'contribuir':
                this.loadContributionOptions();
                break;
            case 'admin':
                this.loadAdminDashboard();
                break;
        }
    }

    initializeMap() {
        // Simulación de inicialización de mapa
        const mapContainer = document.getElementById('interactive-map');
        if (mapContainer) {
            mapContainer.innerHTML = `
                <div class="map-placeholder">
                    <i class="fas fa-map-marked-alt"></i>
                    <p>Mapa Interactivo</p>
                    <small>Aquí se integraría un mapa real (OpenStreetMap, Leaflet, etc.)</small>
                </div>
            `;
        }
    }

    refreshMap() {
        // Actualizar marcadores del mapa basado en filtros actuales
        console.log('Actualizando mapa con hechos filtrados');
        this.updateFactsList();
    }

    updateFactsList() {
        const factsList = document.querySelector('.facts-list');
        if (!factsList) return;

        const filteredFacts = this.getFilteredFacts();
        
        factsList.innerHTML = filteredFacts.map(fact => `
            <div class="fact-item" data-id="${fact.id}">
                <div class="fact-header">
                    <h4>${fact.title}</h4>
                    <span class="fact-date">${this.formatDate(fact.date)}</span>
                </div>
                <p class="fact-description">${fact.description}</p>
                <div class="fact-tags">
                    ${fact.tags.map(tag => `<span class="tag">${tag}</span>`).join('')}
                </div>
                <div class="fact-actions">
                    <button class="btn-secondary" onclick="metaMapa.viewFactDetails('${fact.id}')">
                        <i class="fas fa-eye"></i> Ver detalles
                    </button>
                </div>
            </div>
        `).join('');
    }

    performSearch() {
        const query = document.querySelector('.search-input').value.trim();
        console.log('Buscando:', query);
        
        if (query) {
            this.facts = this.facts.filter(fact => 
                fact.title.toLowerCase().includes(query.toLowerCase()) ||
                fact.description.toLowerCase().includes(query.toLowerCase()) ||
                fact.tags.some(tag => tag.toLowerCase().includes(query.toLowerCase()))
            );
        } else {
            this.loadMockData(); // Recargar todos los datos
        }
        
        this.updateFactsList();
        this.refreshMap();
    }

    applyFilters() {
        const collectionFilter = document.querySelectorAll('.filter-select')[0].value;
        const typeFilter = document.querySelectorAll('.filter-select')[1].value;
        
        console.log('Aplicando filtros:', { collectionFilter, typeFilter });
        
        let filteredFacts = [...this.facts];
        
        if (collectionFilter) {
            filteredFacts = filteredFacts.filter(fact => 
                fact.collection === collectionFilter
            );
        }
        
        if (typeFilter) {
            filteredFacts = filteredFacts.filter(fact => 
                fact.type === typeFilter
            );
        }
        
        this.displayFilteredFacts(filteredFacts);
    }

    displayFilteredFacts(facts) {
        // Actualizar la visualización con los hechos filtrados
        console.log('Mostrando hechos filtrados:', facts.length);
        this.updateFactsList();
    }

    getFilteredFacts() {
        // Retorna los hechos filtrados actuales
        return this.facts.slice(0, 10); // Limitar para demo
    }

    showContributionForm(type) {
        if (!this.isLoggedIn) {
            this.showModal('loginModal');
            return;
        }

        const formContainer = document.querySelector('.contribution-form');
        if (!formContainer) return;

        let formContent = '';
        
        switch(type) {
            case 'fact':
                formContent = this.generateFactForm();
                break;
            case 'collection':
                formContent = this.generateCollectionForm();
                break;
            case 'verification':
                formContent = this.generateVerificationForm();
                break;
        }
        
        formContainer.innerHTML = formContent;
        this.setupFormValidation();
    }
    selectNavigationMode(mode) {
    // Actualizar modo seleccionado
    document.querySelectorAll('.nav-option').forEach(option => {
        option.classList.remove('active');
    });
    document.querySelector(`[data-mode="${mode}"]`).classList.add('active');
    
    this.currentNavigationMode = mode;
    
    // Ocultar selector de modo y mostrar interfaz principal
    document.getElementById('navigationMode').style.display = 'none';
    
    // Configurar interfaz según el modo
    this.configureInterfaceForMode(mode);
    
    console.log(`Modo seleccionado: ${mode}`);
}

configureInterfaceForMode(mode) {
    const header = document.querySelector('.main-header');
    
    switch(mode) {
        case 'explorer':
            // Enfocar en visualización
            this.switchSection('visualizar');
            header.classList.add('explorer-mode');
            break;
        case 'contributor':
            // Enfocar en contribución
            this.switchSection('contribuir');
            header.classList.add('contributor-mode');
            break;
        case 'analyst':
            // Enfocar en análisis
            this.switchSection('visualizar');
            header.classList.add('analyst-mode');
            this.showAdvancedFilters();
            break;
    }
}

showRequestForm(requestType) {
    // Ocultar todos los formularios de solicitud
    document.querySelectorAll('.modification-form, .deletion-form').forEach(form => {
        form.style.display = 'none';
    });
    
    // Mostrar el formulario correspondiente
    if (requestType === 'modify') {
        document.getElementById('modificationForm').style.display = 'block';
    } else if (requestType === 'delete') {
        document.getElementById('deletionForm').style.display = 'block';
    }
    
    console.log(`Mostrando formulario de: ${requestType}`);
}

submitModificationRequest(form) {
    const formData = new FormData(form);
    const requestData = {
        factId: formData.get('factId') || document.getElementById('factId').value,
        reason: formData.get('reason') || document.getElementById('modificationReason').value,
        changes: formData.get('changes') || document.getElementById('suggestedChanges').value,
        type: 'modification'
    };
    
    console.log('Enviando solicitud de modificación:', requestData);
    
    // Validar datos
    if (!requestData.factId || !requestData.reason) {
        this.showNotification('Faltan campos obligatorios', 'error');
        return;
    }
    
    // Simular envío
    this.showNotification('Solicitud de modificación enviada correctamente', 'success');
    form.reset();
    document.getElementById('modificationForm').style.display = 'none';
}

submitDeletionRequest(form) {
    const formData = new FormData(form);
    const requestData = {
        factId: formData.get('factId') || document.getElementById('deleteFactId').value,
        reason: formData.get('reason') || document.getElementById('deletionReason').value,
        evidence: formData.get('evidence'),
        type: 'deletion'
    };
    
    console.log('Enviando solicitud de eliminación:', requestData);
    
    // Validar datos
    if (!requestData.factId || !requestData.reason) {
        this.showNotification('Faltan campos obligatorios', 'error');
        return;
    }
    
    // Simular envío
    this.showNotification('Solicitud de eliminación enviada correctamente', 'success');
    form.reset();
    document.getElementById('deletionForm').style.display = 'none';
}

toggleResultsView(btn) {
    // Actualizar botones de toggle
    document.querySelectorAll('.toggle-btn').forEach(b => b.classList.remove('active'));
    btn.classList.add('active');
    
    const factsList = document.querySelector('.facts-list');
    if (!factsList) return;
    
    // Cambiar vista
    if (btn.querySelector('.fa-list')) {
        factsList.classList.remove('grid-view');
        factsList.classList.add('list-view');
    } else {
        factsList.classList.remove('list-view');
        factsList.classList.add('grid-view');
    }
}

handleLogin(form) {
    const formData = new FormData(form);
    const email = formData.get('email') || document.getElementById('loginEmail').value;
    const password = formData.get('password') || document.getElementById('loginPassword').value;
    
    if (!email || !password) {
        this.showNotification('Por favor completa todos los campos', 'error');
        return;
    }
    
    // Simular autenticación
    this.simulateLogin(email, password);
}

handleRegister(form) {
    const formData = new FormData(form);
    const userData = {
        name: formData.get('name') || document.getElementById('registerName').value,
        email: formData.get('email') || document.getElementById('registerEmail').value,
        password: formData.get('password') || document.getElementById('registerPassword').value
    };
    
    if (!userData.name || !userData.email || !userData.password) {
        this.showNotification('Por favor completa todos los campos', 'error');
        return;
    }
    
    console.log('Registrando usuario:', userData);
    
    // Simular registro exitoso
    this.showNotification('Usuario registrado correctamente', 'success');
    this.simulateLogin(userData.email, userData.password);
}

showAdvancedFilters() {
    // Crear modal de filtros avanzados
    const advancedFiltersModal = document.createElement('div');
    advancedFiltersModal.className = 'modal';
    advancedFiltersModal.id = 'advancedFiltersModal';
    advancedFiltersModal.innerHTML = `
        <div class="modal-content">
            <span class="close">&times;</span>
            <h2><i class="fas fa-sliders-h"></i> Filtros Avanzados</h2>
            <form id="advancedFiltersForm">
                <div class="form-group">
                    <label>Rango de fechas</label>
                    <div class="form-row">
                        <input type="date" name="dateFrom" placeholder="Desde">
                        <input type="date" name="dateTo" placeholder="Hasta">
                    </div>
                </div>
                <div class="form-group">
                    <label>Estado de verificación</label>
                    <select name="verificationStatus">
                        <option value="">Todos</option>
                        <option value="verified">Verificado</option>
                        <option value="unverified">No verificado</option>
                        <option value="pending">Pendiente</option>
                    </select>
                </div>
                <div class="form-group">
                    <label>Ubicación</label>
                    <input type="text" name="location" placeholder="Ciudad, región o coordenadas">
                </div>
                <div class="form-actions">
                    <button type="button" onclick="metaMapa.closeModal()" class="btn-secondary">Cancelar</button>
                    <button type="submit" class="btn-primary">Aplicar Filtros</button>
                </div>
            </form>
        </div>
    `;
    
    // Agregar al DOM si no existe
    if (!document.getElementById('advancedFiltersModal')) {
        document.body.appendChild(advancedFiltersModal);
    }
    
    this.showModal('advancedFiltersModal');
}

    generateFactForm() {
        return `
            <form class="fact-form" id="factForm">
                <div class="form-section">
                    <h3><i class="fas fa-info-circle"></i> Información Básica</h3>
                    <div class="form-group">
                        <label for="factTitle">Título del hecho *</label>
                        <input type="text" id="factTitle" name="title" required>
                    </div>
                    <div class="form-group">
                        <label for="factDescription">Descripción detallada *</label>
                        <textarea id="factDescription" name="description" required></textarea>
                    </div>
                    <div class="form-row">
                        <div class="form-group">
                            <label for="factDate">Fecha del hecho</label>
                            <input type="date" id="factDate" name="date">
                        </div>
                        <div class="form-group">
                            <label for="factCollection">Colección</label>
                            <select id="factCollection" name="collection">
                                <option value="">Seleccionar colección</option>
                                <option value="derechos-humanos">Derechos Humanos</option>
                                <option value="medio-ambiente">Medio Ambiente</option>
                                <option value="corrupcion">Corrupción</option>
                                <option value="educacion">Educación</option>
                            </select>
                        </div>
                    </div>
                </div>

                <div class="form-section">
                    <h3><i class="fas fa-map-marker-alt"></i> Ubicación</h3>
                    <div class="form-row">
                        <div class="form-group">
                            <label for="factLatitude">Latitud</label>
                            <input type="number" id="factLatitude" name="latitude" step="any">
                        </div>
                        <div class="form-group">
                            <label for="factLongitude">Longitud</label>
                            <input type="number" id="factLongitude" name="longitude" step="any">
                        </div>
                    </div>
                    <div class="form-group">
                        <label for="factAddress">Dirección o referencia</label>
                        <input type="text" id="factAddress" name="address">
                    </div>
                </div>

                <div class="form-section">
                    <h3><i class="fas fa-tags"></i> Etiquetas y Clasificación</h3>
                    <div class="form-group">
                        <label for="factTags">Etiquetas (separadas por comas)</label>
                        <input type="text" id="factTags" name="tags" class="tags-input">
                        <div class="tags-container"></div>
                    </div>
                </div>

                <div class="form-section">
                    <h3><i class="fas fa-paperclip"></i> Archivos Adjuntos</h3>
                    <div class="form-group">
                        <div class="file-upload">
                            <i class="fas fa-cloud-upload-alt"></i>
                            <p>Arrastra archivos aquí o haz clic para seleccionar</p>
                            <input type="file" multiple accept="image/*,video/*,audio/*,.pdf,.doc,.docx">
                        </div>
                    </div>
                </div>

                <div class="form-actions">
                    <button type="button" class="btn-secondary" onclick="metaMapa.cancelForm()">
                        Cancelar
                    </button>
                    <button type="submit" class="btn-primary">
                        <i class="fas fa-save"></i> Guardar Hecho
                    </button>
                </div>
            </form>
        `;
    }

    generateCollectionForm() {
        return `
            <form class="collection-form" id="collectionForm">
                <div class="form-section">
                    <h3><i class="fas fa-folder-plus"></i> Nueva Colección</h3>
                    <div class="form-group">
                        <label for="collectionName">Nombre de la colección *</label>
                        <input type="text" id="collectionName" name="name" required>
                    </div>
                    <div class="form-group">
                        <label for="collectionDescription">Descripción</label>
                        <textarea id="collectionDescription" name="description"></textarea>
                    </div>
                    <div class="form-group">
                        <label>
                            <input type="checkbox" name="isPublic" checked>
                            Hacer colección pública
                        </label>
                    </div>
                </div>
                <div class="form-actions">
                    <button type="button" class="btn-secondary" onclick="metaMapa.cancelForm()">
                        Cancelar
                    </button>
                    <button type="submit" class="btn-primary">
                        <i class="fas fa-plus"></i> Crear Colección
                    </button>
                </div>
            </form>
        `;
    }

    generateVerificationForm() {
        return `
            <form class="verification-form" id="verificationForm">
                <div class="form-section">
                    <h3><i class="fas fa-check-circle"></i> Verificar Hecho</h3>
                    <div class="form-group">
                        <label for="factSelect">Seleccionar hecho a verificar</label>
                        <select id="factSelect" name="factId" required>
                            <option value="">Seleccionar hecho</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label for="verificationStatus">Estado de verificación</label>
                        <select id="verificationStatus" name="status" required>
                            <option value="">Seleccionar estado</option>
                            <option value="verified">Verificado</option>
                            <option value="partially-verified">Parcialmente verificado</option>
                            <option value="unverified">No verificado</option>
                            <option value="false">Falso</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label for="verificationNotes">Notas de verificación</label>
                        <textarea id="verificationNotes" name="notes"></textarea>
                    </div>
                </div>
                <div class="form-actions">
                    <button type="button" class="btn-secondary" onclick="metaMapa.cancelForm()">
                        Cancelar
                    </button>
                    <button type="submit" class="btn-primary">
                        <i class="fas fa-check"></i> Enviar Verificación
                    </button>
                </div>
            </form>
        `;
        
    }

    setupFormHandlers() {
        // Manejar envío de formularios
        document.addEventListener('submit', (e) => {
            if (e.target.matches('#factForm')) {
                e.preventDefault();
                this.submitFactForm(e.target);
            } else if (e.target.matches('#collectionForm')) {
                e.preventDefault();
                this.submitCollectionForm(e.target);
            } else if (e.target.matches('#verificationForm')) {
                e.preventDefault();
                this.submitVerificationForm(e.target);
            }
        });
    }

    submitFactForm(form) {
        const formData = new FormData(form);
        const factData = Object.fromEntries(formData);
        
        console.log('Enviando hecho:', factData);
        
        // Simular envío
        this.showNotification('Hecho enviado correctamente', 'success');
        this.cancelForm();
    }

    submitCollectionForm(form) {
        const formData = new FormData(form);
        const collectionData = Object.fromEntries(formData);
        
        console.log('Creando colección:', collectionData);
        
        this.showNotification('Colección creada correctamente', 'success');
        this.cancelForm();
    }

    submitVerificationForm(form) {
        const formData = new FormData(form);
        const verificationData = Object.fromEntries(formData);
        
        console.log('Enviando verificación:', verificationData);
        
        this.showNotification('Verificación enviada correctamente', 'success');
        this.cancelForm();
    }

    cancelForm() {
        const formContainer = document.querySelector('.contribution-form');
        if (formContainer) {
            formContainer.innerHTML = `
                <div style="text-align: center; padding: 3rem;">
                    <i class="fas fa-hand-point-up" style="font-size: 3rem; color: var(--primary-blue); margin-bottom: 1rem;"></i>
                    <h3>Selecciona una opción para contribuir</h3>
                    <p style="color: var(--gray-600);">Elige una de las opciones de arriba para comenzar a contribuir al mapa colaborativo.</p>
                </div>
            `;
        }
    }

    setupModalHandlers() {
        // Manejar clics en elementos de cierre de modal
        document.addEventListener('click', (e) => {
            if (e.target.matches('.close') || e.target.matches('.modal')) {
                this.closeModal();
            }
        });

        // Manejar tecla Escape
        document.addEventListener('keydown', (e) => {
            if (e.key === 'Escape') {
                this.closeModal();
            }
        });

        // Tabs de autenticación
        document.addEventListener('click', (e) => {
            if (e.target.matches('.tab-btn')) {
                this.switchAuthTab(e.target.dataset.tab);
            }
        });
        
    }

 showModal(modalId) {
    // Primero cerrar cualquier modal activo
    this.closeModal();
    
    let modal = document.getElementById(modalId);
    
    // Si el modal no existe en el HTML, buscarlo por clase o crear dinámicamente
    if (!modal) {
        if (modalId === 'loginModal' || modalId === 'registerModal') {
            modal = document.getElementById('authModal');
            if (modalId === 'registerModal') {
                // Cambiar a tab de registro
                setTimeout(() => this.switchAuthTab('register'), 100);
            }
        }
    }
    
    if (modal) {
        modal.classList.add('active');
        document.body.style.overflow = 'hidden';
    }
}

    closeModal() {
        const activeModal = document.querySelector('.modal.active');
        if (activeModal) {
            activeModal.classList.remove('active');
            document.body.style.overflow = '';
        }
    }

    switchAuthTab(tabName) {
        // Actualizar botones de tab
        document.querySelectorAll('.tab-btn').forEach(btn => {
            btn.classList.remove('active');
        });
        document.querySelector(`[data-tab="${tabName}"]`).classList.add('active');

        // Actualizar contenido de tab
        document.querySelectorAll('.tab-content').forEach(content => {
            content.classList.remove('active');
        });
        document.getElementById(tabName).classList.add('active');
    }

    setupFileUpload() {
        document.addEventListener('change', (e) => {
            if (e.target.matches('input[type="file"]')) {
                this.handleFileUpload(e.target);
            }
        });

        // Drag and drop
        document.addEventListener('dragover', (e) => {
            if (e.target.closest('.file-upload')) {
                e.preventDefault();
                e.target.closest('.file-upload').classList.add('dragover');
            }
        });

        document.addEventListener('dragleave', (e) => {
            if (e.target.closest('.file-upload')) {
                e.target.closest('.file-upload').classList.remove('dragover');
            }
        });

        document.addEventListener('drop', (e) => {
            const fileUpload = e.target.closest('.file-upload');
            if (fileUpload) {
                e.preventDefault();
                fileUpload.classList.remove('dragover');
                
                const files = e.dataTransfer.files;
                const input = fileUpload.querySelector('input[type="file"]');
                input.files = files;
                this.handleFileUpload(input);
            }
        });
    }

    handleFileUpload(input) {
        const files = Array.from(input.files);
        console.log('Archivos seleccionados:', files.map(f => f.name));
        
        // Mostrar preview de archivos
        const fileUpload = input.closest('.file-upload');
        if (files.length > 0) {
            fileUpload.innerHTML = `
                <i class="fas fa-check-circle" style="color: var(--success);"></i>
                <p>${files.length} archivo(s) seleccionado(s)</p>
                <small>${files.map(f => f.name).join(', ')}</small>
            `;
        }
    }

    setupTagsInput() {
        document.addEventListener('keypress', (e) => {
            if (e.target.matches('.tags-input') && e.key === 'Enter') {
                e.preventDefault();
                this.addTag(e.target);
            }
        });

        document.addEventListener('input', (e) => {
            if (e.target.matches('.tags-input') && e.target.value.includes(',')) {
                this.addTag(e.target);
            }
        });
    }

    addTag(input) {
        const value = input.value.trim();
        const tags = value.split(',').map(tag => tag.trim()).filter(tag => tag);
        
        if (tags.length === 0) return;
        
        const container = input.parentNode.querySelector('.tags-container');
        
        tags.forEach(tagText => {
            if (tagText && !this.tagExists(container, tagText)) {
                const tag = document.createElement('span');
                tag.className = 'tag';
                tag.innerHTML = `
                    ${tagText}
                    <button type="button" class="tag-remove" onclick="this.parentNode.remove()">
                        <i class="fas fa-times"></i>
                    </button>
                `;
                container.appendChild(tag);
            }
        });
        
        input.value = '';
    }

    tagExists(container, tagText) {
        const existingTags = Array.from(container.querySelectorAll('.tag'))
            .map(tag => tag.textContent.trim());
        return existingTags.includes(tagText);
    }

    setupFormValidation() {
        // Validación en tiempo real
        document.querySelectorAll('input[required], textarea[required], select[required]').forEach(field => {
            field.addEventListener('blur', () => {
                this.validateField(field);
            });
        });
    }

    validateField(field) {
        const isValid = field.checkValidity();
        field.classList.toggle('invalid', !isValid);
        
        // Mostrar mensaje de error
        let errorMsg = field.parentNode.querySelector('.error-message');
        if (!isValid) {
            if (!errorMsg) {
                errorMsg = document.createElement('span');
                errorMsg.className = 'error-message';
                errorMsg.style.color = 'var(--danger)';
                errorMsg.style.fontSize = '0.875rem';
                errorMsg.style.marginTop = '0.5rem';
                errorMsg.style.display = 'block';
                field.parentNode.appendChild(errorMsg);
            }
            errorMsg.textContent = field.validationMessage;
        } else if (errorMsg) {
            errorMsg.remove();
        }
    }

    loadContributionOptions() {
        // Cargar opciones de contribución dinámicamente
        console.log('Cargando opciones de contribución');
    }

    loadAdminDashboard() {
        if (!this.isLoggedIn || !this.currentUser?.isAdmin) {
            this.showNotification('Acceso denegado', 'error');
            this.switchSection('visualizar');
            return;
        }
        
        console.log('Cargando dashboard de administración');
        // Cargar estadísticas y datos de administración
    }

    viewFactDetails(factId) {
        const fact = this.facts.find(f => f.id === factId);
        if (fact) {
            console.log('Mostrando detalles del hecho:', fact);
            // Mostrar modal con detalles del hecho
        }
    }

    showNotification(message, type = 'info') {
        const notification = document.createElement('div');
        notification.className = `notification notification-${type}`;
        notification.style.cssText = `
            position: fixed;
            top: 20px;
            right: 20px;
            background: var(--${type === 'error' ? 'danger' : type === 'success' ? 'success' : 'info'});
            color: white;
            padding: 1rem 1.5rem;
            border-radius: var(--border-radius);
            box-shadow: var(--shadow-lg);
            z-index: 3000;
            opacity: 0;
            transform: translateX(100%);
            transition: var(--transition);
        `;
        notification.textContent = message;
        
        document.body.appendChild(notification);
        
        // Animar entrada
        setTimeout(() => {
            notification.style.opacity = '1';
            notification.style.transform = 'translateX(0)';
        }, 100);
        
        // Auto-remove
        setTimeout(() => {
            notification.style.opacity = '0';
            notification.style.transform = 'translateX(100%)';
            setTimeout(() => notification.remove(), 300);
        }, 3000);
    }

    formatDate(dateString) {
        const date = new Date(dateString);
        return date.toLocaleDateString('es-ES', {
            year: 'numeric',
            month: 'long',
            day: 'numeric'
        });
    }

    loadMockData() {
        // Datos de ejemplo para la demostración
        this.facts = [
            {
                id: '1',
                title: 'Deforestación en la Amazonía',
                description: 'Registro de actividad de deforestación ilegal detectada por satélite',
                date: '2025-06-15',
                latitude: -3.4653,
                longitude: -62.2159,
                tags: ['medio-ambiente', 'amazonía', 'deforestación'],
                collection: 'medio-ambiente',
                type: 'imagen',
                verified: true
            },
            {
                id: '2',
                title: 'Manifestación pacífica',
                description: 'Registro de manifestación pacífica por derechos laborales',
                date: '2025-06-20',
                latitude: -34.6118,
                longitude: -58.3960,
                tags: ['derechos-humanos', 'manifestación', 'trabajo'],
                collection: 'derechos-humanos',
                type: 'video',
                verified: false
            },
            {
                id: '3',
                title: 'Construcción irregular',
                description: 'Edificación sin permisos en zona protegida',
                date: '2025-06-25',
                latitude: -23.5505,
                longitude: -46.6333,
                tags: ['corrupción', 'construcción', 'irregularidad'],
                collection: 'corrupcion',
                type: 'imagen',
                verified: true
            }
        ];
        
        this.updateFactsList();
    }

    // Simulación de autenticación
    simulateLogin(username, password) {
        // Simulación simple
        if (username && password) {
            this.isLoggedIn = true;
            this.currentUser = {
                username: username,
                isAdmin: username === 'admin'
            };
            
            this.updateUserInterface();
            this.closeModal();
            this.showNotification('Sesión iniciada correctamente', 'success');
            
            // Mostrar panel de admin si es administrador
            if (this.currentUser.isAdmin) {
                document.querySelector('[data-section="admin"]').style.display = 'block';
            }
        }
    }

    updateUserInterface() {
        const userActions = document.querySelector('.user-actions');
        if (this.isLoggedIn && userActions) {
            userActions.innerHTML = `
                <span>Bienvenido, ${this.currentUser.username}</span>
                <button class="btn-secondary" onclick="metaMapa.logout()">Cerrar Sesión</button>
            `;
        }
    }

    logout() {
        this.isLoggedIn = false;
        this.currentUser = null;
        
        const userActions = document.querySelector('.user-actions');
        if (userActions) {
            userActions.innerHTML = `
                <button class="btn-secondary" id="loginBtn">Iniciar Sesión</button>
                <button class="btn-primary" id="registerBtn">Registrarse</button>
            `;
            
            // Re-asignar event listeners
            document.getElementById('loginBtn').addEventListener('click', () => {
                this.showModal('loginModal');
            });
            document.getElementById('registerBtn').addEventListener('click', () => {
                this.showModal('registerModal');
            });
        }
        
        // Ocultar panel de admin
        document.querySelector('[data-section="admin"]').style.display = 'none';
        
        this.showNotification('Sesión cerrada', 'info');
    }
}


// Inicializar la aplicación cuando el DOM esté listo
document.addEventListener('DOMContentLoaded', () => {
    window.metaMapa = new MetaMapa();
});

// Función para mostrar el selector de modo al cargar
document.addEventListener('DOMContentLoaded', () => {
    // Mostrar selector de navegación al inicio
    const navigationMode = document.getElementById('navigationMode');
    if (navigationMode) {
        navigationMode.style.display = 'block';
    }
    
    // Ocultar secciones principales hasta seleccionar modo
    document.querySelectorAll('.main-section').forEach(section => {
        section.style.display = 'none';
    });
});

// Manejo de cancelación de formularios de solicitud
document.addEventListener('click', (e) => {
    if (e.target.matches('.modification-form .btn-secondary') || 
        e.target.matches('.deletion-form .btn-secondary')) {
        e.target.closest('.modification-form, .deletion-form').style.display = 'none';
    }
});

// Manejo del modal de autenticación con IDs correctos
document.addEventListener('DOMContentLoaded', () => {
    const loginBtn = document.getElementById('loginBtn');
    const registerBtn = document.getElementById('registerBtn');
    
    if (loginBtn) {
        loginBtn.addEventListener('click', () => {
            window.metaMapa.showModal('authModal');
            setTimeout(() => window.metaMapa.switchAuthTab('login'), 100);
        });
    }
    
    if (registerBtn) {
        registerBtn.addEventListener('click', () => {
            window.metaMapa.showModal('authModal');
            setTimeout(() => window.metaMapa.switchAuthTab('register'), 100);
        });
    }
});

// Funciones globales para compatibilidad con onclick en HTML
window.showModal = (modalId) => window.metaMapa?.showModal(modalId);
window.closeModal = () => window.metaMapa?.closeModal();
window.simulateLogin = (username, password) => window.metaMapa?.simulateLogin(username, password);