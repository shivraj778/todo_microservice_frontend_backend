package com.example.todo.service.impl;

import com.example.todo.client.TodoFeignClient;
import com.example.todo.dto.*;
import com.example.todo.service.TodoService;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoServiceImpl implements TodoService {

    private final TodoFeignClient client;

    public TodoServiceImpl(TodoFeignClient client) {
        this.client = client;
    }

    @Override
    public boolean addUser(UserRegistrationDto userRegistrationDto) {
        return false;
    }

    @Override
    @Cacheable(value = "responseDto", key = "#id")
    public List<ResponseTodoDto> getByUserId(String id) {
        return client.getToDoList(id).getBody();
    }

    @Override
    @CacheEvict(value = "responseDto",key = "#id")
    public void addTodo(String id,TodoDto todoDto) {
        client.addTodo(todoDto);
    }

    @Override
    public ResponseUserDetails findUserDetailsById(long id) {
        return client.getUserDetails(id).getBody();
    }

    @Override
    public Long getUserIdByUserName(LoginDto loginDto) {
        return client.getUerId(loginDto).getBody();
    }
}
