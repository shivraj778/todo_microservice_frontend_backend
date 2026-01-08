package com.example.todo.client;

import com.example.todo.dto.*;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "dockertest",fallback = TodoFallBack.class) //url = "http://localhost:8081/user")
public interface TodoFeignClient {

    @PostMapping("/user/create")
    public ResponseEntity<ResponseDto> createUserAccount(@Valid @RequestBody UserRegistrationDto userRegistrationDto);

    @PostMapping("/user/addTodo")
    public ResponseEntity<ResponseDto> addTodo(@RequestBody @Valid TodoDto todoDto);

    @GetMapping("/user/get/todos/{id}")
    public ResponseEntity<List<ResponseTodoDto>> getToDoList(@PathVariable String id);

    @GetMapping("/user/get/{id}")
    public ResponseEntity<ResponseUserDetails> getUserDetails(@PathVariable long id);

    @PostMapping("/user/login")
    public ResponseEntity<Long> getUerId(@RequestBody LoginDto loginDto);


}
