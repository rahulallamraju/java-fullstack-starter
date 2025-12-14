
async function fetchHealth() {
  try {
    const res = await fetch('/api/health');
    document.getElementById('health').textContent = await res.text();
  } catch (e) {
    document.getElementById('health').textContent = 'error';
  }
}
async function fetchTodos() {
  const ul = document.getElementById('list');
  ul.innerHTML = '';
  try {
    const res = await fetch('/api/todos');
    const data = await res.json();
    data.forEach(t => {
      const li = document.createElement('li');
      li.textContent = `${t.title} ${t.completed ? '✅' : ''}`;
      ul.appendChild(li);
    });
  } catch (e) {
    ul.innerHTML = '<li>Error loading todos</li>';
  }
}
document.getElementById('todo-form').addEventListener('submit', async (e) => {
  e.preventDefault();
  const title = document.getElementById('title').value.trim();
  if (!title) return;
  await fetch('/api/todos', { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify({ title, completed: false }) });
  document.getElementById('title').value = '';
  fetchTodos();
});
fetchHealth();
fetchTodos();
