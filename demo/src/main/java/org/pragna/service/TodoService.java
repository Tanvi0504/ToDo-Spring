package org.pragna.service;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.pragna.model.Todo;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;


@Service
public class TodoService {
    private static final Path DAT_FILE_PATH = Path.of("data/todos.dat");
    private final ObjectMapper objectMapper = new ObjectMapper();

    private List<Todo> todos = new ArrayList<>();
    

    public TodoService() {
        try{
            if (DAT_FILE_PATH.toFile().exists()) {
                Todo[] todoArray = objectMapper.readValue(DAT_FILE_PATH.toFile(), Todo[].class);
                todos = new ArrayList<>(List.of(todoArray));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    public List<Todo> getAllTodos() {
        if (todos.isEmpty()) {
            // todos.add(new Todo(1, "Buy groceries", "Milk, Bread, Eggs", false));
            // todos.add(new Todo(2, "Read a book", "Finish reading 'The Great Gatsby'", false));
        }
        return todos;
    }

    private void saveTodosToFile(List<Todo> todos) {
        try {
            objectMapper.writeValue(DAT_FILE_PATH.toFile(), todos);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addTodo(Todo todo) {
        todos.add(todo);
        saveTodosToFile(todos);
    }

    public void updateTodo(int id, Todo updatedTodo) {
        for (int i = 0; i < todos.size(); i++) {
            if (todos.get(i).getId() == id) {
                todos.set(i, updatedTodo);
                saveTodosToFile(todos);
                return;
            }
        }
    }

    public void deleteTodo(int id) {
        todos.removeIf(todo -> todo.getId() == id);
        saveTodosToFile(todos);
    }
}