// Variables globales
const API_BASE = '/api/v1';
let currentIngredients = [];
let defaultDespensa = null;

// Elementos del DOM
const managerCardBtn = document.getElementById('manager-card');
const managerPopover = document.getElementById('manager-popover');
const managerNameEl = document.getElementById('manager-name');
const managerAvatarEl = document.getElementById('manager-avatar');
const managerUsernameEl = document.getElementById('manager-username');
const managerEmailEl = document.getElementById('manager-email');
const managerPhoneEl = document.getElementById('manager-phone');

const ingredientsTbody = document.getElementById('ingredients-tbody');
const totalIngredientsCountEl = document.getElementById('total-ingredients-count');
const criticalIngredientsCountEl = document.getElementById('critical-ingredients-count');
const criticalKpiCard = document.getElementById('critical-kpi-card');
const despensaInfoEl = document.getElementById('despensa-info');
const toastContainer = document.getElementById('toast-container');

// Formularios y modales
const formAdd = document.getElementById('form-add');
const formEdit = document.getElementById('form-edit');
const btnConfirmDelete = document.getElementById('btn-confirm-delete');

// Iconos SVG estilo Lucide (sin dependencia externa)
const ICONS = {
    edit: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><path d="M17 3a2.85 2.83 0 1 1 4 4L7.5 20.5 2 22l1.5-5.5Z"/><path d="m15 5 4 4"/></svg>',
    trash: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><path d="M3 6h18"/><path d="M19 6v14c0 1-1 2-2 2H7c-1 0-2-1-2-2V6"/><path d="M8 6V4c0-1 1-2 2-2h4c1 0 2 1 2 2v2"/><line x1="10" x2="10" y1="11" y2="17"/><line x1="14" x2="14" y1="11" y2="17"/></svg>',
    check: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><circle cx="12" cy="12" r="10"/><path d="m9 12 2 2 4-4"/></svg>',
    alert: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><circle cx="12" cy="12" r="10"/><line x1="12" x2="12" y1="8" y2="12"/><line x1="12" x2="12.01" y1="16" y2="16"/></svg>'
};

// Inicialización de eventos
document.addEventListener('DOMContentLoaded', () => {
    initApp();

    document.getElementById('btn-open-add').addEventListener('click', () => {
        openModal('modal-add');
        setTimeout(() => document.getElementById('add-nombre').focus(), 80);
    });

    // Cierre de modales mediante botones data-close-modal
    document.querySelectorAll('[data-close-modal]').forEach(btn => {
        btn.addEventListener('click', () => closeModal(btn.dataset.closeModal));
    });

    // Cierre de modales al hacer click fuera del contenido
    document.querySelectorAll('.modal').forEach(modal => {
        modal.addEventListener('click', (event) => {
            if (event.target === modal) {
                closeModal(modal.id);
            }
        });
    });

    // Cierre con Escape (modales y popover)
    document.addEventListener('keydown', (event) => {
        if (event.key === 'Escape') {
            document.querySelectorAll('.modal.active').forEach(modal => closeModal(modal.id));
            closeManagerPopover();
        }
    });

    // Popover del encargado/gerente
    managerCardBtn.addEventListener('click', (event) => {
        event.stopPropagation();
        const isOpen = managerCardBtn.getAttribute('aria-expanded') === 'true';
        if (isOpen) {
            closeManagerPopover();
        } else {
            managerCardBtn.setAttribute('aria-expanded', 'true');
            managerPopover.hidden = false;
        }
    });

    document.addEventListener('click', (event) => {
        if (!managerPopover.hidden && !managerPopover.contains(event.target) && !managerCardBtn.contains(event.target)) {
            closeManagerPopover();
        }
    });

    formAdd.addEventListener('submit', handleAddIngrediente);
    formEdit.addEventListener('submit', handleUpdateStock);
    btnConfirmDelete.addEventListener('click', handleDeleteIngrediente);
});

function closeManagerPopover() {
    managerCardBtn.setAttribute('aria-expanded', 'false');
    managerPopover.hidden = true;
}

// Notificaciones flotantes (Toast) seguras contra XSS
function showToast(message, type = 'success') {
    const toast = document.createElement('div');
    toast.className = `toast ${type}`;

    const iconWrapper = document.createElement('span');
    iconWrapper.innerHTML = type === 'error' ? ICONS.alert : ICONS.check;

    const span = document.createElement('span');
    span.textContent = message;

    toast.appendChild(iconWrapper);
    toast.appendChild(span);
    toastContainer.appendChild(toast);

    setTimeout(() => {
        toast.style.opacity = '0';
        toast.style.transform = 'translateX(24px)';
        toast.style.transition = 'all 0.25s ease';
        setTimeout(() => toast.remove(), 260);
    }, 3200);
}

// Manejo de modales
function openModal(modalId) {
    document.getElementById(modalId).classList.add('active');
}

function closeModal(modalId) {
    document.getElementById(modalId).classList.remove('active');
    if (modalId === 'modal-add') {
        formAdd.reset();
    }
}

// Extrae mensaje de error estructurado desde GlobalExceptionHandler
async function extractBackendError(response, fallbackMessage) {
    try {
        const data = await response.json();
        if (data && data.details && typeof data.details === 'object') {
            const firstDetail = Object.values(data.details)[0];
            if (firstDetail) return String(firstDetail);
        }
        if (data && data.error) return String(data.error);
    } catch (_) {
        // Sin cuerpo JSON parseable
    }
    return fallbackMessage;
}

// Inicialización de datos reales
async function initApp() {
    try {
        await Promise.all([loadGerente(), loadDespensa(), loadIngredientes()]);
    } catch (error) {
        console.error('Error al inicializar la app:', error);
        showToast('Error al conectar con el servidor.', 'error');
    }
}

// Cargar gerente desde /api/v1/gerentes
async function loadGerente() {
    try {
        const response = await fetch(`${API_BASE}/gerentes`);
        if (!response.ok) throw new Error('No se pudieron cargar los gerentes');
        const gerentes = await response.json();

        if (gerentes && gerentes.length > 0) {
            const gerente = gerentes[0];
            const nombre = gerente.nombre || 'Sin nombre';
            managerNameEl.textContent = nombre;
            managerAvatarEl.textContent = nombre.trim().charAt(0).toUpperCase() || 'G';
            managerUsernameEl.textContent = gerente.usuario || '—';
            managerEmailEl.textContent = gerente.correo || '—';
            managerPhoneEl.textContent = gerente.telefono || '—';
        } else {
            managerNameEl.textContent = 'No asignado';
            managerAvatarEl.textContent = 'G';
        }
    } catch (e) {
        console.error('Error al traer el gerente:', e);
        managerNameEl.textContent = 'Error al cargar';
    }
}

// Cargar despensa desde /api/v1/despensas
async function loadDespensa() {
    try {
        const response = await fetch(`${API_BASE}/despensas`);
        if (!response.ok) throw new Error('No se pudieron cargar las despensas');
        const despensas = await response.json();

        if (despensas && despensas.length > 0) {
            defaultDespensa = despensas[0];
            despensaInfoEl.textContent = `#${defaultDespensa.id}`;
        } else {
            despensaInfoEl.textContent = '...';
            await createDefaultDespensa();
        }
    } catch (e) {
        console.error('Error al traer la despensa:', e);
        despensaInfoEl.textContent = '#1';
    }
}

async function createDefaultDespensa() {
    try {
        const response = await fetch(`${API_BASE}/despensas`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ ingredientes: [] })
        });
        if (response.ok) {
            defaultDespensa = await response.json();
            despensaInfoEl.textContent = `#${defaultDespensa.id}`;
        }
    } catch (e) {
        console.error('Error al crear despensa por defecto:', e);
    }
}

// Cargar ingredientes desde /api/v1/ingredientes
async function loadIngredientes() {
    try {
        const response = await fetch(`${API_BASE}/ingredientes`);
        if (!response.ok) throw new Error('No se pudieron cargar los ingredientes');
        currentIngredients = await response.json();
        renderIngredients(currentIngredients);
    } catch (e) {
        console.error('Error al traer ingredientes:', e);
        ingredientsTbody.innerHTML = '';
        const tr = document.createElement('tr');
        const td = document.createElement('td');
        td.colSpan = 4;
        td.className = 'table-state table-state-error';
        td.textContent = 'Error al cargar los ingredientes del inventario.';
        tr.appendChild(td);
        ingredientsTbody.appendChild(tr);
    }
}

// Renderizado seguro de la tabla e indicadores reales
function renderIngredients(ingredients) {
    ingredientsTbody.innerHTML = '';

    if (!ingredients || ingredients.length === 0) {
        const tr = document.createElement('tr');
        const td = document.createElement('td');
        td.colSpan = 4;
        td.className = 'table-state';
        td.textContent = 'No hay ingredientes registrados en la hoja de existencias.';
        tr.appendChild(td);
        ingredientsTbody.appendChild(tr);

        totalIngredientsCountEl.textContent = '0';
        criticalIngredientsCountEl.textContent = '0';
        criticalKpiCard.classList.remove('has-alerts');
        return;
    }

    const sorted = [...ingredients].sort((a, b) => a.id - b.id);
    let criticalCount = 0;

    sorted.forEach(ing => {
        const isCritical = ing.stock < 5;
        if (isCritical) {
            criticalCount++;
        }

        const tr = document.createElement('tr');

        const tdId = document.createElement('td');
        tdId.className = 'cell-id';
        tdId.textContent = `#${ing.id}`;

        const tdNombre = document.createElement('td');
        tdNombre.className = 'cell-name';
        tdNombre.textContent = ing.nombre;

        const tdStock = document.createElement('td');
        tdStock.className = 'cell-stock';
        const stockWrap = document.createElement('div');
        stockWrap.className = 'stock-wrapper';

        const stockText = document.createElement('span');
        stockText.textContent = `${ing.stock} kg`;
        stockWrap.appendChild(stockText);

        if (isCritical) {
            const badge = document.createElement('span');
            badge.className = 'stock-badge-low';
            badge.textContent = 'Bajo Stock';
            stockWrap.appendChild(badge);
        }
        tdStock.appendChild(stockWrap);

        const tdActions = document.createElement('td');
        const actionsCell = document.createElement('div');
        actionsCell.className = 'actions-cell';

        const btnEdit = document.createElement('button');
        btnEdit.type = 'button';
        btnEdit.className = 'btn-icon btn-edit';
        btnEdit.title = 'Editar existencia';
        btnEdit.setAttribute('aria-label', `Editar ${ing.nombre}`);
        btnEdit.innerHTML = ICONS.edit;
        btnEdit.addEventListener('click', () => openEditModal(ing.id, ing.nombre, ing.stock));

        const btnDelete = document.createElement('button');
        btnDelete.type = 'button';
        btnDelete.className = 'btn-icon btn-delete';
        btnDelete.title = 'Eliminar ingrediente';
        btnDelete.setAttribute('aria-label', `Eliminar ${ing.nombre}`);
        btnDelete.innerHTML = ICONS.trash;
        btnDelete.addEventListener('click', () => openDeleteModal(ing.id, ing.nombre));

        actionsCell.appendChild(btnEdit);
        actionsCell.appendChild(btnDelete);
        tdActions.appendChild(actionsCell);

        tr.appendChild(tdId);
        tr.appendChild(tdNombre);
        tr.appendChild(tdStock);
        tr.appendChild(tdActions);

        ingredientsTbody.appendChild(tr);
    });

    totalIngredientsCountEl.textContent = String(sorted.length);
    criticalIngredientsCountEl.textContent = String(criticalCount);
    criticalKpiCard.classList.toggle('has-alerts', criticalCount > 0);
}

// Registrar nuevo ingrediente
async function handleAddIngrediente(e) {
    e.preventDefault();
    const nombre = document.getElementById('add-nombre').value.trim();
    const stockRaw = document.getElementById('add-stock').value.trim();

    if (!nombre) {
        showToast('El nombre del ingrediente es obligatorio.', 'error');
        return;
    }

    if (/^\s*\d+\s*$/.test(nombre)) {
        showToast('El nombre del ingrediente no puede contener únicamente números.', 'error');
        return;
    }

    if (!/^\d+$/.test(stockRaw)) {
        showToast('El stock debe ser un número entero mayor o igual a 0.', 'error');
        return;
    }

    const stock = parseInt(stockRaw, 10);
    const nombreUpper = nombre.toUpperCase();
    const isDuplicate = currentIngredients.some(ing => ing.nombre.toUpperCase() === nombreUpper);
    if (isDuplicate) {
        showToast(`El ingrediente "${nombre}" ya está registrado.`, 'error');
        return;
    }

    try {
        const payload = { nombre, stock };
        if (defaultDespensa) {
            payload.despensa = { id: defaultDespensa.id };
        }

        const response = await fetch(`${API_BASE}/ingredientes`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        });

        if (response.ok) {
            showToast('Ingrediente registrado con éxito.');
            closeModal('modal-add');
            await loadIngredientes();
        } else {
            const errorMsg = await extractBackendError(response, 'No se pudo guardar el ingrediente.');
            showToast(errorMsg, 'error');
        }
    } catch (err) {
        console.error('Error al guardar ingrediente:', err);
        showToast('Error de red al guardar el ingrediente.', 'error');
    }
}

// Abrir modal de edición
function openEditModal(id, nombre, stock) {
    document.getElementById('edit-id').value = id;
    document.getElementById('edit-nombre').value = nombre;
    document.getElementById('edit-stock').value = stock;
    openModal('modal-edit');
    setTimeout(() => document.getElementById('edit-stock').focus(), 80);
}

// Actualizar stock
async function handleUpdateStock(e) {
    e.preventDefault();
    const id = document.getElementById('edit-id').value;
    const nombre = document.getElementById('edit-nombre').value;
    const stockRaw = document.getElementById('edit-stock').value.trim();

    if (!/^\d+$/.test(stockRaw)) {
        showToast('El stock debe ser un número entero mayor o igual a 0.', 'error');
        return;
    }

    const stock = parseInt(stockRaw, 10);

    try {
        const payload = {
            id: parseInt(id, 10),
            nombre,
            stock
        };

        if (defaultDespensa) {
            payload.despensa = { id: defaultDespensa.id };
        }

        const response = await fetch(`${API_BASE}/ingredientes/${id}`, {
            method: 'PUT',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        });

        if (response.ok) {
            showToast('Stock actualizado con éxito.');
            closeModal('modal-edit');
            await loadIngredientes();
        } else {
            const errorMsg = await extractBackendError(response, 'No se pudo actualizar el ingrediente.');
            showToast(errorMsg, 'error');
        }
    } catch (err) {
        console.error('Error al actualizar stock:', err);
        showToast('Error de red al actualizar el stock.', 'error');
    }
}

// Abrir modal de confirmación de eliminación
function openDeleteModal(id, nombre) {
    document.getElementById('delete-id').value = id;
    document.getElementById('delete-prompt').textContent = `¿Desea eliminar "${nombre}" de la hoja de existencias?`;
    openModal('modal-delete');
}

// Eliminar ingrediente
async function handleDeleteIngrediente() {
    const id = document.getElementById('delete-id').value;
    try {
        const response = await fetch(`${API_BASE}/ingredientes/${id}`, {
            method: 'DELETE'
        });

        if (response.ok || response.status === 204) {
            showToast('Ingrediente eliminado del inventario.');
            closeModal('modal-delete');
            await loadIngredientes();
        } else {
            const errorMsg = await extractBackendError(response, 'No se pudo eliminar el ingrediente.');
            showToast(errorMsg, 'error');
        }
    } catch (err) {
        console.error('Error al eliminar ingrediente:', err);
        showToast('Error de red al eliminar el ingrediente.', 'error');
    }
}
