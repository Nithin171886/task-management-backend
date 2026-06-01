package com.amdox.taskmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.amdox.taskmanagement.entity.Sprint;

@Repository
public interface SprintRepository extends JpaRepository<Sprint, Long> {

}