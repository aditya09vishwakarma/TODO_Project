package com.ToDoList.TODO.application.service;

import com.ToDoList.TODO.application.model.Task;
import com.ToDoList.TODO.application.repo.ListRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    @Autowired
    private ListRepo repo;

    public List<Task> getAllTasks() {
        return repo.findAll();
    }

    public void addTask(String title) {
       Task task = new Task();
       task.setTitle(title);
       task.setCompleted(false);
       repo.save(task);
    }

    public void deleteTask(int id) {
        repo.deleteById(id);
    }

    public void toggleTask(int id) {
        Task task=repo.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid ID" ));
        task.setCompleted(!task.getCompleted());
        repo.save(task);
    }
}
