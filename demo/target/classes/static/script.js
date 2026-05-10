const API_URL = "http://localhost:8080";

async function fetchTodos() {
    const response = await fetch(API_URL + "/");
    const todos = await response.json();

    const todoList = document.getElementById("todoList");
    todoList.innerHTML = "";

    todos.forEach(todo => {
        const div = document.createElement("div");

        div.className = "todo-item";

        div.innerHTML = `
            <h3>${todo.title}</h3>
            <p>${todo.description}</p>
            <p>Completed: ${todo.completed}</p>

            <button class="delete-btn"
                onclick="deleteTodo(${todo.id})">
                Delete
            </button>
        `;

        todoList.appendChild(div);
    });
}

async function addTodo() {

    const id = document.getElementById("id").value;
    const title = document.getElementById("title").value;
    const description = document.getElementById("description").value;

    const todo = {
        id: parseInt(id),
        title: title,
        description: description,
        completed: false
    };

    await fetch(API_URL + "/add", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(todo)
    });

    fetchTodos();

    document.getElementById("id").value = "";
    document.getElementById("title").value = "";
    document.getElementById("description").value = "";
}

async function deleteTodo(id) {

    await fetch(API_URL + "/delete/" + id, {
        method: "DELETE"
    });

    fetchTodos();
}

fetchTodos();