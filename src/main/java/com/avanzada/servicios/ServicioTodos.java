package com.avanzada.servicios;

import com.avanzada.db.Todo;
import com.avanzada.dto.TodoDto;
import com.avanzada.repo.TodoRepository;
import com.avanzada.client.UsersRestClient;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.modelmapper.ModelMapper;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ServicioTodos {

    @Inject
    TodoRepository todoRepository;
    @Inject ModelMapper mapper;

    @Inject
    @RestClient
    UsersRestClient usersClient;

    @Transactional
    public void create(TodoDto dto) {
        Todo todo = mapper.map(dto, Todo.class);
        todoRepository.persist(todo);
    }

    @Transactional
    public boolean update(Integer id, TodoDto dto) {
        return todoRepository.findByIdOptional(id).map(t -> {
            t.setTitle(dto.getTitle());
            t.setCompleted(dto.getCompleted());
            t.setUserId(dto.getUserId());
            return true;
        }).orElse(false);
    }

    @Transactional
    public boolean delete(Integer id) {
        return todoRepository.deleteById(id);
    }

    public Optional<TodoDto> findById(Integer id) {
        return todoRepository.findByIdOptional(id).map(todo -> {
            TodoDto dto = new TodoDto();
            mapper.map(todo, dto);
            dto.setUser(usersClient.findById(todo.getUserId()));
            return dto;
        });
    }

    public List<TodoDto> findAll() {

        List<Todo> todos = todoRepository.listAll();


        return todos.stream()
                .map(todo -> {
                    TodoDto dto = new TodoDto();
                    mapper.map(todo, dto);
                    dto.setUser(usersClient.findById(todo.getUserId()));
                    return dto;
                })
                .toList();
    }
}
