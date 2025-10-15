package com.todo.Task.Tracker.repository;

import com.todo.Task.Tracker.entity.TaskEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;



public interface TaskRepository extends MongoRepository<TaskEntity,String> {
   List<TaskEntity> findByTaskStatus(String taskStatus);
}
