document.addEventListener('DOMContentLoaded', function() {
    const newTaskInput = document.getElementById('newTaskInput');
    const addTaskBtn = document.getElementById('addTaskBtn');

    // Add new task (only if authenticated and button is present)
    if (addTaskBtn && newTaskInput) {
        addTaskBtn.addEventListener('click', addNewTask);
        newTaskInput.addEventListener('keypress', function(e) {
            if (e.key === 'Enter') {
                addNewTask();
            }
        });
    }

    // Initialize existing tasks
    initializeTaskListeners();
});

function getCsrf() {
    const token = document.querySelector('meta[name="_csrf"]')?.getAttribute('content');
    const header = document.querySelector('meta[name="_csrf_header"]')?.getAttribute('content');
    return { token, header };
}

function addNewTask() {
    const input = document.getElementById('newTaskInput');
    const description = input.value.trim();

    if (!description) {
        alert('Please enter a task description');
        return;
    }

    const csrf = getCsrf();
    const headers = {
        'Content-Type': 'application/json'
    };
    if (csrf && csrf.header && csrf.token) {
        headers[csrf.header] = csrf.token;
    }

    fetch('/api/todos', {
        method: 'POST',
        headers,
        body: JSON.stringify({ description: description })
    })
        .then(response => response.json())
        .then(() => {
            window.location.reload();
        })
        .catch(error => {
            console.error('Error adding task:', error);
            alert('Failed to add task');
        });
}

function initializeTaskListeners() {
    // Toggle completion
    document.querySelectorAll('.task-checkbox').forEach(checkbox => {
        checkbox.addEventListener('change', function() {
            const taskId = this.dataset.taskId;
            const completed = this.checked;
            toggleTaskCompletion(taskId, completed);
        });
    });

    // Edit buttons
    document.querySelectorAll('.btn-edit').forEach(button => {
        button.addEventListener('click', function() {
            const taskId = this.dataset.taskId;
            enableEditMode(taskId);
        });
    });

    // Delete buttons
    document.querySelectorAll('.btn-delete').forEach(button => {
        button.addEventListener('click', function() {
            const taskId = this.dataset.taskId;
            deleteTask(taskId);
        });
    });
}

function toggleTaskCompletion(taskId, completed) {
    const csrf = getCsrf();
    const headers = {};
    if (csrf && csrf.header && csrf.token) {
        headers[csrf.header] = csrf.token;
    }

    fetch(`/api/todos/${taskId}/toggle?completed=${completed}`, {
        method: 'PATCH',
        headers
    })
        .then(response => {
            if (response.ok) {
                const taskItem = document.querySelector(`[data-task-id="${taskId}"]`).closest('.task-item');
                if (completed) {
                    taskItem.classList.add('completed');
                } else {
                    taskItem.classList.remove('completed');
                }
            }
        })
        .catch(error => {
            console.error('Error toggling task:', error);
            alert('Failed to update task');
        });
}

function enableEditMode(taskId) {
    const taskItem = document.querySelector(`.btn-edit[data-task-id="${taskId}"]`).closest('.task-item');
    const descriptionSpan = taskItem.querySelector('.task-description');
    const actionsDiv = taskItem.querySelector('.task-actions');

    const currentDescription = descriptionSpan.textContent;

    // Replace description with input
    descriptionSpan.innerHTML = `<input type="text" class="task-edit-input" value="${currentDescription}" data-task-id="${taskId}">`;

    // Replace actions with save/cancel buttons
    actionsDiv.innerHTML = `
        <button class="btn btn-save" onclick="saveTask(${taskId})">Save</button>
        <button class="btn btn-cancel" onclick="cancelEdit(${taskId}, '${currentDescription.replace(/'/g, "\\'")}')">Cancel</button>
    `;

    // Focus the input
    const input = taskItem.querySelector('.task-edit-input');
    input.focus();
    input.select();

    // Allow Enter to save
    input.addEventListener('keypress', function(e) {
        if (e.key === 'Enter') {
            saveTask(taskId);
        } else if (e.key === 'Escape') {
            cancelEdit(taskId, currentDescription);
        }
    });
}

function saveTask(taskId) {
    const input = document.querySelector(`.task-edit-input[data-task-id="${taskId}"]`);
    const newDescription = input.value.trim();

    if (!newDescription) {
        alert('Task description cannot be empty');
        return;
    }

    const csrf = getCsrf();
    const headers = {
        'Content-Type': 'application/json'
    };
    if (csrf && csrf.header && csrf.token) {
        headers[csrf.header] = csrf.token;
    }

    fetch(`/api/todos/${taskId}`, {
        method: 'PUT',
        headers,
        body: JSON.stringify({ description: newDescription })
    })
        .then(response => {
            if (response.ok) {
                window.location.reload();
            } else {
                throw new Error('Failed to update task');
            }
        })
        .catch(error => {
            console.error('Error updating task:', error);
            alert('Failed to update task');
        });
}

function cancelEdit(taskId, originalDescription) {
    window.location.reload();
}

function deleteTask(taskId) {
    if (!confirm('Are you sure you want to delete this task?')) {
        return;
    }

    const csrf = getCsrf();
    const headers = {};
    if (csrf && csrf.header && csrf.token) {
        headers[csrf.header] = csrf.token;
    }

    fetch(`/api/todos/${taskId}`, {
        method: 'DELETE',
        headers
    })
        .then(response => {
            if (response.ok) {
                window.location.reload();
            } else {
                throw new Error('Failed to delete task');
            }
        })
        .catch(error => {
            console.error('Error deleting task:', error);
            alert('Failed to delete task');
        });
}