package com.restapi.auth.service;



import com.restapi.auth.dto.TaskRequest;
import com.restapi.auth.dto.TaskResponse;

import java.util.List;

public interface TaskService {

    TaskResponse createTask(TaskRequest request, String username);

    TaskResponse getTaskById(Long id, String username);

    List<TaskResponse> getAllTasks(String username);

    TaskResponse updateTask(Long id, TaskRequest request, String username);

    void deleteTask(Long id, String username);
}

