package com.dockertest.dao;

import com.dockertest.model.UserRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDao extends JpaRepository<UserRegistration,Long> {

    UserRegistration findByEmail(String name);
}
