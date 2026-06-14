package com.ToDoList.TODO.application;

import com.ToDoList.TODO.application.model.Task;
import com.ToDoList.TODO.application.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
//@RequestMapping("/")
public class TaskController {
    @Autowired
    private TaskService service;

    @GetMapping
    private String GetTasks(Model model){
        List<Task> tasks = service.getAllTasks();
        model.addAttribute("tasks",tasks);
        return "tasks";
    }
    @PostMapping
    public String addTask(@RequestParam String title){
        service.addTask(title);
        return "redirect:/"; // redirect: -> refresh the page
    }
    @GetMapping("/{id}/delete")
    private String deleteTask(@PathVariable int id){
        service.deleteTask(id);
        return "redirect:/";
    }
    @GetMapping("/{id}/toggle")
    private String toggleTask(@PathVariable int id){
        service.toggleTask(id);
        return "redirect:/";
    }
}
