package com.restapi.auth.controller;
import com.restapi.auth.dto.TaskRequest;
import com.restapi.auth.entity.Task;
import com.restapi.auth.entity.User;
import com.restapi.auth.exception.ResourceNotFoundException;
import com.restapi.auth.repository.TaskRepository;
import com.restapi.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowire;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    @Autowired
    private TaskRepository taskRepo;
    @Autowired private UserRepository userRepo;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody TaskRequest req, Authentication auth) {
        User user = (User) auth.getPrincipal();

        Task t = new Task();
        t.setTitle(req.getTitle());
        t.setDescription(req.getDescription());
        t.setPriority(req.getPriority());
        t.setUser(user);

        taskRepo.save(t);
        return ResponseEntity.ok(t);
    }

    @GetMapping
    public ResponseEntity<?> list(Authentication auth) {
        User user = (User) auth.getPrincipal();
        return ResponseEntity.ok(taskRepo.findByUser(user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id, Authentication auth) {
        User user = (User) auth.getPrincipal();
        Task task = taskRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        if (!task.getUser().getId().equals(user.getId()))
            return ResponseEntity.status(403).body("Not authorized");

        taskRepo.delete(task);
        return ResponseEntity.ok("Deleted");
    }
}
