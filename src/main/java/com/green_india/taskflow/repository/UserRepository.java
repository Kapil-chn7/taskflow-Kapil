/*
 * @Author: Kapil Chauhan
 * @Problem: 
 * @Started: Do not edit
 * @LastEdited: Do not edit
 */
package com.green_india.taskflow.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.green_india.taskflow.entity.Users;

public interface UserRepository extends JpaRepository<Users, UUID>{

    Users findByEmail(String email);
}
