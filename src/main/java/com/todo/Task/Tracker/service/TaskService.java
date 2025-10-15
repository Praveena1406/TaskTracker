package com.todo.Task.Tracker.service;


import com.todo.Task.Tracker.dto.TaskDto;
import com.todo.Task.Tracker.entity.TaskEntity;
import com.todo.Task.Tracker.repository.TaskRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class TaskService {

    TaskRepository taskRepository;

    public void addTask(TaskDto taskDto){
        TaskEntity taskEntity = TaskEntity.builder()
                .task_description(taskDto.getTask_description())
                .taskStatus(taskDto.getTaskStatus())
                .task_createdAt(LocalDateTime.now())
                .task_updatedAt(LocalDateTime.now())
                .build();

        taskRepository.save(taskEntity);
    }

    public void updateTask(String task_id, TaskDto taskDto){
//        without using Builder method
//        TaskEntity taskEntity = taskRepository.findById(task_id)
//                .orElseThrow(()-> new RuntimeException("Task not found"));
//        taskEntity.setTask_description(taskDto.getTask_description());
//        taskEntity.setTask_status(taskDto.getTask_status());
//        taskEntity.setTask_createdAt(LocalDateTime.now());
//        taskEntity.setTask_updatedAt(LocalDateTime.now());
//
//        taskRepository.save(taskEntity);

        TaskEntity exisitingTask = taskRepository.findById(task_id)
                .orElseThrow(()->new RuntimeException("Task not found"));

        TaskEntity updatedTask = TaskEntity.builder()
                .task_id(exisitingTask.getTask_id())
                .task_description(taskDto.getTask_description())
                .taskStatus(taskDto.getTaskStatus())
                .task_createdAt(exisitingTask.getTask_createdAt())
                .task_updatedAt(LocalDateTime.now())
                .build();

        taskRepository.save(updatedTask);
    }

    public void deleteTask(String task_id){
        TaskEntity taskEntity = taskRepository.findById(task_id)
                .orElseThrow(()->new RuntimeException("Task not found"));
        taskRepository.delete(taskEntity);
    }

    public List<TaskEntity> getAllTask(){
        List<TaskEntity> taskEntity = taskRepository.findAll();
        return taskEntity;
    }

    public TaskEntity updateTaskStatus(String task_id,TaskDto taskDto) {
        TaskEntity existingTaskStatus = taskRepository.findById(task_id)
                .orElseThrow(()-> new RuntimeException());

        TaskEntity updatedTaskStatus = TaskEntity.builder()
                .task_id(existingTaskStatus.getTask_id())
                .task_description(existingTaskStatus.getTask_description())
                .taskStatus(taskDto.getTaskStatus())
                .task_createdAt(existingTaskStatus.getTask_createdAt())
                .task_updatedAt(LocalDateTime.now())
                .build();

        return taskRepository.save(updatedTaskStatus);

    }

    public List<TaskEntity> getTaskByStatus(String taskStatus){
        return taskRepository.findByTaskStatus(taskStatus);
    }
}
