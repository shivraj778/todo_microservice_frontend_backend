package com.dockertest.service.impl;

import com.dockertest.dao.TodoDao;
import com.dockertest.dao.UserDao;
import com.dockertest.dto.ResponseTodoDto;
import com.dockertest.dto.ResponseUserDetails;
import com.dockertest.dto.TodoDto;
import com.dockertest.dto.UserRegistrationDto;
import com.dockertest.model.TodoEntity;
import com.dockertest.model.UserRegistration;
import com.dockertest.service.UserService;
import com.dockertest.util.UserUtil;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserDao userDao;
    private final TodoDao todoDao;

    public UserServiceImpl(UserDao userDao, TodoDao todoDao) {
        this.userDao = userDao;
        this.todoDao = todoDao;
    }

    @Override
    public boolean addUser(UserRegistrationDto userRegistrationDto) {
        UserRegistration userRegistration = UserUtil.getUserRegistration(userRegistrationDto);
        UserRegistration userRegistration1 = userDao.save(userRegistration);
        if (userRegistration1 != null) {
            return true;
        }
        return false;
    }

    @Override
    public ResponseUserDetails findUserDetailsById(long id) {
        UserRegistration user = userDao.findById(id).orElseThrow(RuntimeException::new);
        ResponseUserDetails responseUserDetails =  new ResponseUserDetails();
        responseUserDetails.setId(user.getId());
        responseUserDetails.setEmail(user.getEmail());
        responseUserDetails.setName(user.getName());
        responseUserDetails.setTodoDtoList(getTodoList(user.getTodoList(),id));
        return responseUserDetails;
    }

    @Override
    public void addTodo(TodoDto todoDto) {
        UserRegistration user = userDao.findById(todoDto.getUserId()).orElseThrow(()->  new RuntimeException("user Not found"));
        TodoEntity todoEntity = UserUtil.getTodoEntity(todoDto);
        todoEntity.setUserRegistration(user);
        todoDao.save(todoEntity);
    }

    @Override
    public List<ResponseTodoDto> getByUserId(String id) {
        UserRegistration userRegistration = userDao.findById(Long.valueOf(id)).orElseThrow(RuntimeException::new);
        return getTodoList(userRegistration.getTodoList(), Long.parseLong(id));
    }

    @Override
    public long  getUserIdByUserName(String userName) {

        UserRegistration user=  userDao.findByEmail(userName);
        System.out.println(user.getId());
        return user.getId();
    }

    private List<ResponseTodoDto>  getTodoList(List<TodoEntity> todoEntityList,long id) {
        return todoEntityList.stream().map(value->{
            ResponseTodoDto todoDto =  new ResponseTodoDto();
            todoDto.setId(value.getTodoId());
            todoDto.setCompleted(value.isCompleted());
            todoDto.setTitle(value.getTitle());
            todoDto.setDescription(value.getDescription());
            todoDto.setUserId(id);
            return todoDto;
        }).toList();
    }


}
