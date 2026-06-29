// ===================================================
// COMUNIDADES VIRTUALES - Script general
// ===================================================

// ---------- MODALES ----------
function abrirModal(id) {
    const modal = document.getElementById(id);
    if (modal) modal.classList.add('show');
}

function cerrarModal(id) {
    const modal = document.getElementById(id);
    if (modal) modal.classList.remove('show');
}

document.addEventListener('click', function (e) {
    if (e.target.classList && e.target.classList.contains('modal-overlay')) {
        e.target.classList.remove('show');
    }
});

// ---------- TABS ----------
function activarTab(grupo, boton, panelId) {
    document.querySelectorAll('.tabs[data-grupo="' + grupo + '"] .tab').forEach(t => t.classList.remove('active'));
    boton.classList.add('active');
    if (panelId) {
        document.querySelectorAll('[data-panel-grupo="' + grupo + '"]').forEach(p => p.style.display = 'none');
        const panel = document.getElementById(panelId);
        if (panel) panel.style.display = 'block';
    }
}

// ---------- CONTADOR DE CARACTERES ----------
function inicializarContadores() {
    document.querySelectorAll('[data-maxlength]').forEach(function (el) {
        const max = parseInt(el.getAttribute('data-maxlength'), 10);
        const counter = document.getElementById(el.getAttribute('data-counter'));
        function actualizar() {
            const len = el.value.length;
            if (counter) counter.textContent = len + '/' + max;
        }
        el.addEventListener('input', actualizar);
        actualizar();
    });
}

// ---------- CHAT (Mensajes) ----------
function seleccionarChat(item, nombre) {
    document.querySelectorAll('.chat-item').forEach(i => i.classList.remove('active'));
    item.classList.add('active');
    const empty = document.getElementById('chatEmpty');
    const win = document.getElementById('chatWindow');
    if (empty) empty.style.display = 'none';
    if (win) {
        win.style.display = 'flex';
        const header = document.getElementById('chatHeaderNombre');
        if (header) header.textContent = nombre;
    }
}

function enviarMensaje(event) {
    event.preventDefault();
    const input = document.getElementById('mensajeInput');
    const body = document.getElementById('chatBody');
    if (input && input.value.trim() !== '' && body) {
        const bubble = document.createElement('div');
        bubble.className = 'bubble enviado';
        bubble.textContent = input.value.trim();
        body.appendChild(bubble);
        body.scrollTop = body.scrollHeight;
        input.value = '';
    }
    return false;
}

// ---------- SIDEBAR: marcar item activo segun la URL ----------
document.addEventListener('DOMContentLoaded', function () {
    inicializarContadores();
    const path = window.location.pathname;
    document.querySelectorAll('.sidebar .menu-item').forEach(function (item) {
        const href = item.getAttribute('data-path');
        if (href && path.indexOf(href) !== -1) {
            item.classList.add('active');
        }
    });
});

// ---------- Eliminar fila de tabla con confirmacion ----------
function confirmarEliminacion(modalId, callback) {
    abrirModal(modalId);
    const btnConfirmar = document.getElementById(modalId + 'Confirmar');
    if (btnConfirmar) {
        btnConfirmar.onclick = function () {
            if (callback) callback();
            cerrarModal(modalId);
        };
    }
}
