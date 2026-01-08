package com.dockertest.service;

import com.dockertest.dto.ResponseTodoDto;
import com.dockertest.dto.ResponseUserDetails;
import com.dockertest.dto.TodoDto;
import com.dockertest.dto.UserRegistrationDto;

import java.util.List;

public interface UserService {
    boolean addUser(UserRegistrationDto userRegistrationDto);

    ResponseUserDetails findUserDetailsById(long id);

    void addTodo(TodoDto todoDto);

    List<ResponseTodoDto> getByUserId(String id);

    long  getUserIdByUserName(String userName);
}
