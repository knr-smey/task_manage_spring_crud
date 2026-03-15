package com.example.spring_structure_crud.services;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.spring_structure_crud.dto.task.TaskRequestDTO;
import com.example.spring_structure_crud.dto.task.TaskResponseDTO;
import com.example.spring_structure_crud.mappers.TaskMapper;
import com.example.spring_structure_crud.models.TaskModel;
import com.example.spring_structure_crud.repositories.TaskRepository;

@Service
// @RequiredArgsConstructor
public class TaskService {

    public final TaskRepository taskRepository;

    // Constructor
    public TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }

    // Create Data with Move file
    public TaskResponseDTO create(TaskRequestDTO dto) throws IOException{

        TaskModel task = TaskMapper.toEntity(dto);

        MultipartFile file = dto.getImage();

        if(!file.isEmpty()){

            String fileName = UUID.randomUUID()+"_"+file.getOriginalFilename();

            Path uploadPath = Paths.get("uploads");
            if(!Files.exists(uploadPath)){
                Files.createDirectories(uploadPath);
            }

            Files.copy(file.getInputStream(), uploadPath.resolve(fileName));

            task.setImage("uploads/"+fileName);

            taskRepository.save(task);
        }

        return TaskMapper.toResponse(task);
    }

    public List<TaskResponseDTO> getall(){
        return taskRepository.findAll()
               .stream()
               .map(TaskMapper::toResponse).collect(Collectors.toList());
    }

    public TaskResponseDTO update(Long id, TaskRequestDTO dto) throws IOException {

        TaskModel task = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));

        TaskMapper.updateEntity(task,dto);

        MultipartFile file = dto.getImage();

        if (file != null && !file.isEmpty()) {

            // delete old image
            if (task.getImage() != null) {
                Path oldPath = Paths.get(task.getImage());
                Files.deleteIfExists(oldPath);
            }

            // upload new image
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

            Path uploadPath = Paths.get("uploads");

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Files.copy(file.getInputStream(), uploadPath.resolve(fileName));

            task.setImage("uploads/" + fileName);
        }

        taskRepository.save(task);

        return TaskMapper.toResponse(task);
    }

    // DELETE
    public void delete(Long id) throws IOException{

        TaskModel task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if(task.getImage() != null){

            Path path = Paths.get(task.getImage());
            Files.deleteIfExists(path);
        }

        taskRepository.delete(task);
    }
}
