package org.pragna.service;

import java.util.ArrayList;
import java.util.List;

import org.pragna.model.Todo;
import org.springframework.stereotype.Service;

@Service
public class TodoService {
    private List<Todo> todos = new ArrayList<>();
    

    public List<Todo> getAllTodos() {
        if (todos.isEmpty()) {
            // todos.add(new Todo(1, "Buy groceries", "Milk, Bread, Eggs", false));
            // todos.add(new Todo(2, "Read a book", "Finish reading 'The Great Gatsby'", false));
        }
        return todos;
    }

    public void addTodo(Todo todo) {
        todos.add(todo);
    }

    public void updateTodo(int id, Todo updatedTodo) {
        for (int i = 0; i < todos.size(); i++) {
            if (todos.get(i).getId() == id) {
                todos.set(i, updatedTodo);
                return;
            }
        }
    }

    public void deleteTodo(int id) {
        todos.removeIf(todo -> todo.getId() == id);
    }
}