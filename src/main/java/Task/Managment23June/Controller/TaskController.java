package Task.Managment23June.Controller;

import Task.Managment23June.DTO.CreateTaskRequest;
import Task.Managment23June.DTO.UpdateStatusRequest;
import Task.Managment23June.Model.Task;
import Task.Managment23June.Service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(
            TaskService taskService) {

        this.taskService = taskService;
    }

    @PostMapping
    public Task createTask(
            @RequestBody
            CreateTaskRequest request) {

        return taskService.createTask(
                request);
    }

    @PutMapping("/{taskId}/assign/{userId}")
    public String assignTask(
            @PathVariable Long taskId,
            @PathVariable Long userId) {

        taskService.assignTask(
                taskId,
                userId);

        return "Task Assigned";
    }

    @PutMapping("/{taskId}/status")
    public String updateStatus(
            @PathVariable Long taskId,
            @RequestBody
            UpdateStatusRequest request) {

        taskService.updateStatus(
                taskId,
                request.getStatus());

        return "Status Updated";
    }

    @GetMapping
    public Collection<Task> getAllTasks() {

        return taskService.getAllTasks();
    }

}
