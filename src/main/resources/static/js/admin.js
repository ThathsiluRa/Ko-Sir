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
