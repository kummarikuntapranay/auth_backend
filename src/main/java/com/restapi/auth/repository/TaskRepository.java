package com.restapi.auth.repository;

import com.restapi.auth.entity.Task;
import com.restapi.auth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUser(User user); // FIX
}
