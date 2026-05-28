// Variables globales
const API_BASE = '/api/v1';
let currentIngredients = [];
let defaultDespensa = null;

// Elementos del DOM
const managerNameEl = document.getElementById('manager-name');
const ingredientsTbody = document.getElementById('ingredients-tbody');
const totalIngredientsCountEl = document.getElementById('total-ingredients-count');
const criticalIngredientsCountEl = document.getElementById('critical-ingredients-count');
const toastContainer = document.getElementById('toast-container');

// Formularios y Ventanas Modales
const modalAdd = document.getElementById('modal-add');
const modalEdit = document.getElementById('modal-edit');
const modalDelete = document.getElementById('modal-delete');
const formAdd = document.getElementById('form-add');
const formEdit = document.getElementById('form-edit');
const btnConfirmDelete = document.getElementById('btn-confirm-delete');

// Configurar escuchadores de eventos al cargar el documento
document.addEventListener('DOMContentLoaded', () => {
    initApp();
    
    // Escuchador para abrir el modal de registro
    document.getElementById('btn-open-add').addEventListener('click', () => {
        openModal('modal-add');
    });

    // Escuchadores de envío de formularios
    formAdd.addEventListener('submit', handleAddIngrediente);
    formEdit.addEventListener('submit', handleUpdateStock);
    btnConfirmDelete.addEventListener('click', handleDeleteIngrediente);
});

// Asistente para notificaciones flotantes (Toast)
function showToast(message, type = 'success') {
    const toast = document.createElement('div');
    toast.className = `toast ${type}`;
    
    let icon = '<i class="fa-solid fa-circle-check"></i>';
    if (type === 'error') {
        icon = '<i class="fa-solid fa-circle-exclamation"></i>';
    }
    
    toast.innerHTML = `${icon} <span>${message}</span>`;
    toastContainer.appendChild(toast);
    
    setTimeout(() => {
        toast.style.opacity = '0';
        toast.style.transform = 'translateX(50px)';
        toast.style.transition = 'all 0.3s ease';
        setTimeout(() => toast.remove(), 300);
    }, 3000);
}

// Asistentes para manejo de ventanas modales
function openModal(modalId) {
    document.getElementById(modalId).classList.add('active');
}

function closeModal(modalId) {
    document.getElementById(modalId).classList.remove('active');
    // Limpiar campos si es el modal de adición
    if (modalId === 'modal-add') {
        formAdd.reset();
    }
}

// Inicialización de la aplicación
async function initApp() {
    try {
        await loadGerente();
        await loadDespensa();
        await loadIngredientes();
    } catch (error) {
        console.error('Error al inicializar la app:', error);
        showToast('Error al conectar con la base de datos.', 'error');
    }
}

// Obtener detalles del gerente
async function loadGerente() {
    try {
        const response = await fetch(`${API_BASE}/gerentes`);
        if (!response.ok) throw new Error('No se pudieron cargar los gerentes');
        const gerentes = await response.json();
        
        if (gerentes && gerentes.length > 0) {
            // Mostrar el primer gerente
            const gerente = gerentes[0];
            managerNameEl.textContent = gerente.nombre || 'Sin nombre';
            // Inicial para el avatar
            const firstLetter = (gerente.nombre || 'G')[0].toUpperCase();
            document.getElementById('manager-avatar').innerHTML = firstLetter;
        } else {
            managerNameEl.textContent = 'No asignado';
        }
    } catch (e) {
        console.error('Error al traer el gerente:', e);
        managerNameEl.textContent = 'Error al cargar';
    }
}

// Obtener detalles de la despensa
async function loadDespensa() {
    try {
        const response = await fetch(`${API_BASE}/despensas`);
        if (!response.ok) throw new Error('No se pudieron cargar las despensas');
        const despensas = await response.json();
        
        if (despensas && despensas.length > 0) {
            defaultDespensa = despensas[0];
            document.getElementById('despensa-info').textContent = `#${defaultDespensa.id}`;
        } else {
            document.getElementById('despensa-info').textContent = 'Creando...';
            // Crear automáticamente una despensa si no existe
            await createDefaultDespensa();
        }
    } catch (e) {
        console.error('Error al traer la despensa:', e);
        document.getElementById('despensa-info').textContent = '#1';
    }
}

// Crear despensa por defecto
async function createDefaultDespensa() {
    try {
        const response = await fetch(`${API_BASE}/despensas`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ ingredientes: [] })
        });
        if (response.ok) {
            defaultDespensa = await response.json();
            document.getElementById('despensa-info').textContent = `#${defaultDespensa.id}`;
        }
    } catch (e) {
        console.error('Error al crear despensa por defecto:', e);
    }
}

// Obtener y mostrar ingredientes
async function loadIngredientes() {
    try {
        const response = await fetch(`${API_BASE}/ingredientes`);
        if (!response.ok) throw new Error('No se pudieron cargar los ingredientes');
        currentIngredients = await response.json();
        
        renderIngredients(currentIngredients);
    } catch (e) {
        console.error('Error al traer ingredientes:', e);
        ingredientsTbody.innerHTML = `
            <tr>
                <td colspan="4" style="text-align: center; color: var(--danger);">
                    <i class="fa-solid fa-triangle-exclamation"></i> Error al cargar ingredientes.
                </td>
            </tr>
        `;
    }
}

// Pintar la lista de ingredientes en la tabla HTML
function renderIngredients(ingredients) {
    if (!ingredients || ingredients.length === 0) {
        ingredientsTbody.innerHTML = `
            <tr>
                <td colspan="4" style="text-align: center; color: var(--text-secondary); padding: 2rem;">
                    <i class="fa-solid fa-box-open" style="font-size: 2rem; margin-bottom: 0.5rem; display: block; color: var(--wood-brown);"></i>
                    No hay ingredientes cargados en el libro.
                </td>
            </tr>
        `;
        totalIngredientsCountEl.textContent = '0';
        criticalIngredientsCountEl.textContent = '0';
        return;
    }
    
    // Ordenar ingredientes por ID
    ingredients.sort((a, b) => a.id - b.id);

    ingredientsTbody.innerHTML = '';
    let criticalCount = 0;
    
    ingredients.forEach(ing => {
        const isCritical = ing.stock < 5;
        if (isCritical) {
            criticalCount++;
        }

        const tr = document.createElement('tr');
        tr.innerHTML = `
            <td style="font-weight: 600; color: var(--ink-light);">#${ing.id}</td>
            <td style="font-weight: 500;">${ing.nombre}</td>
            <td style="font-weight: 600;">
                ${ing.stock} kg
                ${isCritical ? '<span class="badge badge-danger" style="margin-left: 0.5rem;">Bajo Stock</span>' : ''}
            </td>
            <td>
                <div class="actions-cell">
                    <button class="btn-icon btn-edit" title="Corregir Pesada" onclick="openEditModal(${ing.id}, '${ing.nombre}', ${ing.stock})">
                        <i class="fa-solid fa-pencil"></i>
                    </button>
                    <button class="btn-icon btn-delete" title="Tachar Registro" onclick="openDeleteModal(${ing.id}, '${ing.nombre}')">
                        <i class="fa-solid fa-trash-can"></i>
                    </button>
                </div>
            </td>
        `;
        
        ingredientsTbody.appendChild(tr);
    });

    totalIngredientsCountEl.textContent = ingredients.length;
    criticalIngredientsCountEl.textContent = criticalCount;
}

// Registrar nuevo ingrediente
async function handleAddIngrediente(e) {
    e.preventDefault();
    const nombre = document.getElementById('add-nombre').value.trim();
    const stockRaw = document.getElementById('add-stock').value;

    if (!nombre) {
        showToast('El nombre no puede estar vacío.', 'error');
        return;
    }

    // Validación JS: no puede consistir únicamente de números (ej. "3123" es bloqueado, pero "Harina 0000" es válido)
    if (/^\s*\d+\s*$/.test(nombre)) {
        showToast('El nombre del ingrediente no puede contener únicamente números.', 'error');
        return;
    }

    // Validación JS: sin letras permitidas en el stock
    if (!/^\d+$/.test(stockRaw)) {
        showToast('El stock debe ser un número entero válido sin letras ni símbolos.', 'error');
        return;
    }

    const stock = parseInt(stockRaw);
    const nombreUpper = nombre.toUpperCase();

    // Validación JS: control de artículo duplicado (ignora mayúsculas/minúsculas)
    const isDuplicate = currentIngredients.some(ing => ing.nombre.toUpperCase() === nombreUpper);
    if (isDuplicate) {
        showToast(`El producto "${nombreUpper}" ya está en el registro.`, 'error');
        return;
    }

    try {
        const payload = {
            nombre: nombre,
            stock: stock
        };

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
            showToast('No se pudo guardar el ingrediente.', 'error');
        }
    } catch (err) {
        console.error('Error al guardar ingrediente:', err);
        showToast('Error de red al guardar el ingrediente.', 'error');
    }
}

// Apertura del modal de edición
function openEditModal(id, nombre, stock) {
    document.getElementById('edit-id').value = id;
    document.getElementById('edit-nombre').value = nombre;
    document.getElementById('edit-stock').value = stock;
    openModal('modal-edit');
}

// Actualizar stock
async function handleUpdateStock(e) {
    e.preventDefault();
    const id = document.getElementById('edit-id').value;
    const nombre = document.getElementById('edit-nombre').value;
    const stockRaw = document.getElementById('edit-stock').value;

    // Validación JS: sin letras permitidas en el stock
    if (!/^\d+$/.test(stockRaw)) {
        showToast('El stock debe ser un número entero válido sin letras ni símbolos.', 'error');
        return;
    }

    const stock = parseInt(stockRaw);

    try {
        const payload = {
            id: parseInt(id),
            nombre: nombre,
            stock: stock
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
            showToast('No se pudo actualizar el ingrediente.', 'error');
        }
    } catch (err) {
        console.error('Error al actualizar stock:', err);
        showToast('Error de red al actualizar.', 'error');
    }
}

// Apertura del modal de confirmación de eliminación
function openDeleteModal(id, nombre) {
    document.getElementById('delete-id').value = id;
    document.getElementById('delete-prompt').textContent = `¿Estás seguro de que quieres eliminar "${nombre}" de la despensa?`;
    openModal('modal-delete');
}

// Eliminar ingrediente del libro
async function handleDeleteIngrediente() {
    const id = document.getElementById('delete-id').value;
    try {
        const response = await fetch(`${API_BASE}/ingredientes/${id}`, {
            method: 'DELETE'
        });

        if (response.ok || response.status === 204) {
            showToast('Ingrediente eliminado de la despensa.');
            closeModal('modal-delete');
            await loadIngredientes();
        } else {
            showToast('No se pudo eliminar el ingrediente.', 'error');
        }
    } catch (err) {
        console.error('Error al eliminar ingrediente:', err);
        showToast('Error de red al eliminar.', 'error');
    }
}
