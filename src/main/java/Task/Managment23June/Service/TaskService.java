package Task.Managment23June.Service;

import Task.Managment23June.DTO.CreateTaskRequest;
import Task.Managment23June.Model.Task;
import Task.Managment23June.Model.TaskStatus;
import Task.Managment23June.Model.User;
import Task.Managment23June.Repo.TaskRepository;
import Task.Managment23June.Repo.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final AtomicLong idGenerator =
            new AtomicLong(1);

    public TaskService(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    public Task createTask(CreateTaskRequest createTaskRequest)
    {
         Task task = new Task();
         task.setId(idGenerator.getAndIncrement());
         task.setDescription(createTaskRequest.getDescription());
         task.setPriority(createTaskRequest.getPriority());
         task.setStatus(TaskStatus.TODO);
         taskRepository.save(task);
         return task;
    }
    public void assignTask(Long userId,Long taskId)
    {
        Task task = taskRepository.getById(taskId);
        User user = userRepository.findById(userId);
        if(user==null)
        {
            throw  new RuntimeException( "User not found");
        }
        task.setAssignedUserId(userId);
        taskRepository.save(task);
    }

    public void updateStatus(Long taskId, TaskStatus status)
    {
        Task task = taskRepository.getById(taskId);
        task.setStatus(status);
        taskRepository.save(task);
    }

    public Collection<Task> getAllTasks() {

        return taskRepository.getAllTask();
    }

}
