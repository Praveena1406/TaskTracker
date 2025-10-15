package com.todo.Task.Tracker.controller;

import com.todo.Task.Tracker.dto.TaskDto;
import com.todo.Task.Tracker.entity.TaskEntity;
import com.todo.Task.Tracker.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {

    @Autowired
    TaskService taskService;

    @PostMapping("/addtask")
    public String addTask(@RequestBody TaskDto taskDto){
             
        taskService.addTask(taskDto);
        return "Task created Successfully";
    }

    @PutMapping("/update/{task_id}")
    public String updateTask(@PathVariable String task_id, @RequestBody TaskDto taskDto){
        taskService.updateTask(task_id,taskDto);
        return "Task Updated Successfully";
    }

    @DeleteMapping("/delete/{task_id}")
    public String deleteTask(@PathVariable String task_id){

        taskService.deleteTask(task_id);
        return "Task Deleted Successfully";
    }

    @GetMapping("/getalltask")
    public List<TaskEntity> getAllTask(){
        return taskService.getAllTask();
    }

    @PatchMapping("/taskstatus/{task_id}")
    public TaskEntity updateTaskStatus(@PathVariable String task_id,@RequestBody TaskDto taskDto){
        return taskService.updateTaskStatus(task_id,taskDto);
    }

    @GetMapping("/status/{taskstatus}")
    public List<TaskEntity> getTaskByStatus(@PathVariable String taskstatus){
        return taskService.getTaskByStatus(taskstatus);
    }
}
