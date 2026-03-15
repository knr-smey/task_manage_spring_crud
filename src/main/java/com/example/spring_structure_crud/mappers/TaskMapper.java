package com.example.spring_structure_crud.mappers;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;

import com.example.spring_structure_crud.dto.task.TaskRequestDTO;
import com.example.spring_structure_crud.dto.task.TaskResponseDTO;
import com.example.spring_structure_crud.models.TaskModel;

public class TaskMapper {

    public static TaskModel toEntity(TaskRequestDTO dto){

        TaskModel task = new TaskModel();

        task.setTask(dto.getTask());
        task.setDes(dto.getDes());
        task.setDateline(dto.getDateline());
        task.setStatus(dto.getStatus());

        return task;
        
    }

    // Update
    public static void updateEntity(TaskModel task, TaskRequestDTO dto){    

        task.setTask(dto.getTask());
        task.setDes(dto.getDes());
        task.setDateline(dto.getDateline());
        task.setStatus(dto.getStatus());
        
    }

    public static TaskResponseDTO toResponse(TaskModel task) {

        TaskResponseDTO dto = new TaskResponseDTO();

        dto.setId(task.getId());
        dto.setTask(task.getTask());
        dto.setDes(task.getDes());
        dto.setDateline(task.getDateline());
        dto.setStatus(task.getStatus());
        dto.setImage(task.getImage());

        // dto.setUrlimage("http://localhost:8081/" + task.getImage());
        try {
            if (task.getImage() != null) {

                byte[] imageBytes = Files.readAllBytes(Paths.get(task.getImage()));
                String base64 = Base64.getEncoder().encodeToString(imageBytes);

                dto.setUrlimage("data:image/jpeg;base64," + base64);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        dto.setCreated_at(task.getCreated_at());
        dto.setUpdated_at(task.getUpdated_at());

        return dto;
    }
}
