package com.example.spring_structure_crud.dto.task;

import java.time.LocalDateTime;

import org.springframework.web.multipart.MultipartFile;

import com.example.spring_structure_crud.enums.TaskStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskRequestDTO {

    private String task;
    private String des;
    private LocalDateTime dateline;
    private TaskStatus status;

    // image path
    private MultipartFile image;
    // [size,mimetype,width,heigh,...]
}