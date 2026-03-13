/**
 * TutorConnect Admin — JS
 * Author: Ranasingha
 */

/** Live table filter */
function filterTable(input, tableId) {
    const q    = input.value.toLowerCase();
    const rows = document.querySelectorAll(`#${tableId} tbody tr`);
    rows.forEach(row => {
        row.style.display = row.textContent.toLowerCase().includes(q) ? '' : 'none';
    });
}

/** Modal open / close */
function openModal(id) {
    const el = document.getElementById(id);
    if (el) { el.classList.add('open'); document.body.style.overflow = 'hidden'; }
}
function closeModal(id) {
    const el = document.getElementById(id);
    if (el) { el.classList.remove('open'); document.body.style.overflow = ''; }
}

/** Close modal on backdrop click */
document.addEventListener('click', e => {
    if (e.target.classList.contains('modal')) {
        e.target.classList.remove('open');
        document.body.style.overflow = '';
    }
});

/** Populate edit-user modal */
function openEditModal(id, fullName, email, role, active) {
    document.getElementById('edit-fullName').value = fullName;
    document.getElementById('edit-email').value    = email;

    const roleSelect = document.getElementById('edit-role');
    for (let opt of roleSelect.options) {
        opt.selected = opt.value === role;
    }
    const activeSelect = document.getElementById('edit-active');
    for (let opt of activeSelect.options) {
        opt.selected = opt.value === String(active);
    }

    document.getElementById('editUserForm').action = `/admin/users/${id}/update`;
    openModal('editUserModal');
}

/** Auto-dismiss alerts after 4 s */
document.addEventListener('DOMContentLoaded', () => {
    document.querySelectorAll('.alert').forEach(el => {
        setTimeout(() => {
            el.style.transition = 'opacity .5s ease, transform .5s ease';
            el.style.opacity    = '0';
            el.style.transform  = 'translateY(-6px)';
            setTimeout(() => el.remove(), 500);
        }, 4000);
    });

    /* Staggered row entrance animation */
    document.querySelectorAll('.data-table tbody tr').forEach((row, i) => {
        row.style.animation = `slideUp .35s cubic-bezier(.4,0,.2,1) ${i * 0.03}s both`;
    });
});
