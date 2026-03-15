package com.example.spring_structure_crud.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.spring_structure_crud.models.TaskModel;

public interface TaskRepository extends JpaRepository<TaskModel,Long> {}
