package com.example.spring_structure_crud.dto.task;

import java.sql.Timestamp;
import java.time.LocalDateTime;

import com.example.spring_structure_crud.enums.TaskStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskResponseDTO {

    private Long id;
    private String task;
    private String des;
    private LocalDateTime dateline;
    private TaskStatus status;
    private String image;
    private String urlimage; 
    private Timestamp created_at; 
    private Timestamp updated_at;
}