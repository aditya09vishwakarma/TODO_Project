package com.ToDoList.TODO.application.repo;

import com.ToDoList.TODO.application.model.Task;
import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ListRepo extends JpaRepository<Task,Integer> {

}
