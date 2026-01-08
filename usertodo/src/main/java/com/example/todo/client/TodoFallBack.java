package com.example.todo.client;

import com.example.todo.dto.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TodoFallBack implements TodoFeignClient{
    @Override
    public ResponseEntity<ResponseDto> createUserAccount(UserRegistrationDto userRegistrationDto) {
        return null;
    }

    @Override
    public ResponseEntity<ResponseDto> addTodo(TodoDto todoDto) {
        return null;
    }

    @Override
    public ResponseEntity<List<ResponseTodoDto>> getToDoList(String id) {
        return null;
    }

    @Override
    public ResponseEntity<ResponseUserDetails> getUserDetails(long id) {
        return null;
    }

    @Override
    public ResponseEntity<Long> getUerId(LoginDto loginDto) {
        return null;
    }
}
