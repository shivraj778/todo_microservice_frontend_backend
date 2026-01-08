package com.dockertest.util;

import com.dockertest.dto.TodoDto;
import com.dockertest.dto.UserRegistrationDto;
import com.dockertest.model.TodoEntity;
import com.dockertest.model.UserRegistration;


public class UserUtil {

    public static UserRegistration getUserRegistration(UserRegistrationDto userRegistrationDto) {
        UserRegistration userRegistration =  new UserRegistration();
        userRegistration.setEmail(userRegistrationDto.getEmail());
        userRegistration.setName(userRegistrationDto.getName());
        userRegistration.setPassword(userRegistrationDto.getPassword());
        return userRegistration;
    }

    public static TodoEntity getTodoEntity(TodoDto todoDto) {
        TodoEntity todo = new TodoEntity();
        todo.setCompleted(todoDto.isCompleted());
        todo.setTitle(todoDto.getTitle());
        todo.setDescription(todoDto.getDescription());
        return todo;
    }
}
