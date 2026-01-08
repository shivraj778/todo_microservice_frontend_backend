package com.dockertest.dao;


import com.dockertest.model.TodoEntity;
import com.dockertest.model.UserRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TodoDao extends JpaRepository<TodoEntity,Long> {

    List<TodoEntity> getTodosByUserRegistration(UserRegistration userRegistration);
}
