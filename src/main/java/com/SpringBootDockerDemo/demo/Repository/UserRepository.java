package com.SpringBootDockerDemo.demo.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.SpringBootDockerDemo.demo.entity.User;


public interface UserRepository
        extends JpaRepository<User, Long> {

}