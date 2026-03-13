/**
 * TutorConnect Admin Dashboard — JavaScript
 * Author: Ranasingha
 */

/**
 * Live-filter a data table by searching all cell text.
 * @param {HTMLInputElement} input - the search input element
 * @param {string} tableId        - ID of the <table> to filter
 */
function filterTable(input, tableId) {
    const query = input.value.toLowerCase().trim();
    const rows  = document.querySelectorAll(`#${tableId} tbody tr`);

    rows.forEach(row => {
        const text = row.textContent.toLowerCase();
        row.style.display = text.includes(query) ? '' : 'none';
    });
}

/**
 * Auto-hide flash messages after 4 seconds.
 */
document.addEventListener('DOMContentLoaded', () => {
    document.querySelectorAll('.alert').forEach(el => {
        setTimeout(() => {
            el.style.transition = 'opacity 0.5s ease';
            el.style.opacity    = '0';
            setTimeout(() => el.remove(), 500);
        }, 4000);
    });
});
