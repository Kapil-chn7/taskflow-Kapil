/*
 * @Author: Kapil Chauhan
 * @Problem: 
 * @Started: Do not edit
 * @LastEdited: Do not edit
 */
package com.green_india.taskflow.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.green_india.taskflow.entity.Projects;

public interface ProjectRepository extends JpaRepository<Projects, UUID>{

    List<Projects> findByOwnerId(UUID ownerId);
    Page<Projects> findByOwnerId(UUID ownerId, Pageable pageable);
}
