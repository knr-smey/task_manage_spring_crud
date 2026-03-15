package com.example.spring_structure_crud.controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.spring_structure_crud.dto.task.TaskRequestDTO;
import com.example.spring_structure_crud.dto.task.TaskResponseDTO;
import com.example.spring_structure_crud.services.TaskService;


@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @PostMapping(consumes = "multipart/form-data")
    public TaskResponseDTO create(@ModelAttribute TaskRequestDTO request) throws IOException {
        return taskService.create(request);
    }

    @GetMapping
    public List<TaskResponseDTO> getall(){
        return taskService.getall();
    }

    // UPDATE
    @PutMapping(value="/{id}", consumes="multipart/form-data")
    public TaskResponseDTO update( @PathVariable Long id,@ModelAttribute TaskRequestDTO request) throws IOException {
        return taskService.update(id, request);
    }

     // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) throws IOException {

        taskService.delete(id);

        return "Task deleted successfully";
    }
}