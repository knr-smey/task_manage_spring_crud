package com.example.spring_structure_crud.models;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import com.example.spring_structure_crud.enums.TaskStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tasks")
@Getter
@Setter
public class TaskModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 100)
    private String task; // colunm task leght 100

    private String des; // colunm des leght 255
    
    private LocalDateTime dateline; // colunm dateline leght 6

    @Enumerated(EnumType.STRING)
    private TaskStatus status;// colunm status enum 

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private Timestamp created_at; // colunm datetime when create

    @UpdateTimestamp
    @Column(name = "updated_at")
    private Timestamp updated_at; // colunm update when create

    private String image;
}
