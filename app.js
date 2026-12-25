/* University LMS: интерактивность интерфейса */

function toggleSidebar() {
    document.getElementById('sidebar').classList.toggle('open');
}

/** Создаёт модальное окно подтверждения один раз и переиспользует его. */
function createConfirmModal() {
    const overlay = document.createElement('div');
    overlay.className = 'modal-overlay';
    overlay.innerHTML = `
        <div class="modal" role="dialog" aria-modal="true">
            <h3>Подтверждение удаления</h3>
            <p class="modal-text"></p>
            <div class="modal-actions">
                <button type="button" class="btn btn-ghost" data-cancel>Отмена</button>
                <button type="button" class="btn btn-danger" data-ok>Удалить</button>
            </div>
        </div>`;
    document.body.appendChild(overlay);

    let pending = null;
    const close = () => { overlay.classList.remove('show'); pending = null; };

    overlay.querySelector('[data-cancel]').addEventListener('click', close);
    overlay.addEventListener('click', e => { if (e.target === overlay) close(); });
    overlay.querySelector('[data-ok]').addEventListener('click', () => {
        const action = pending;
        close();
        if (action) action();
    });
    document.addEventListener('keydown', e => { if (e.key === 'Escape') close(); });

    return {
        open(text, onConfirm) {
            overlay.querySelector('.modal-text').textContent = text || 'Вы уверены?';
            pending = onConfirm;
            overlay.classList.add('show');
        }
    };
}

document.addEventListener('DOMContentLoaded', () => {
    // 1. Глобальный поиск: фильтрация строк таблиц на текущей странице
    const search = document.getElementById('globalSearch');
    if (search) {
        search.addEventListener('input', e => {
            const q = e.target.value.trim().toLowerCase();
            document.querySelectorAll('table.searchable tbody tr').forEach(tr => {
                tr.style.display = tr.textContent.toLowerCase().includes(q) ? '' : 'none';
            });
        });
    }

    // 2. Удаление только через модальное окно подтверждения
    const modal = createConfirmModal();
    document.querySelectorAll('form[data-confirm]').forEach(form => {
        form.addEventListener('submit', e => {
            e.preventDefault();
            modal.open(form.dataset.confirm, () => form.submit());
        });
    });

    // 3. Уведомления скрываются сами через несколько секунд
    document.querySelectorAll('.alert').forEach(a => {
        setTimeout(() => a.classList.add('hide'), 3500);
    });

    // 4. Закрывать боковое меню на телефоне при переходе по ссылке
    document.querySelectorAll('.sidebar .nav a').forEach(a => {
        a.addEventListener('click', () => document.getElementById('sidebar').classList.remove('open'));
    });
});
