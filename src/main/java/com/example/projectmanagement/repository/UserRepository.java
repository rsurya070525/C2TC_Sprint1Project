package com.example.projectmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.projectmanagement.entitty.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

}
