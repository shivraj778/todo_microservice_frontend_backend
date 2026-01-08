package com.example.todo.service;

import com.example.todo.dto.*;
import jakarta.validation.Valid;

import java.util.List;

public interface TodoService {
    boolean addUser(@Valid UserRegistrationDto userRegistrationDto);

    List<ResponseTodoDto> getByUserId(String id);

    void addTodo(String id,TodoDto todoDto);

    ResponseUserDetails findUserDetailsById(long id);

    Long getUserIdByUserName(LoginDto loginDto);
}
