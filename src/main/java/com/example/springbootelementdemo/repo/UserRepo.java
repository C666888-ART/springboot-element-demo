package com.example.springbootelementdemo.repo;

import com.example.springbootelementdemo.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {
    Page<User> findByUsernameContaining(String username, Pageable pageable);
}

