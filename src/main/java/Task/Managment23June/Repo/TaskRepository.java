package Task.Managment23June.Repo;

import Task.Managment23June.Model.Task;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class TaskRepository {
    private final Map<Long, Task> taskMap = new ConcurrentHashMap<>();

    public void save(Task task)
    {
        taskMap.put(task.getId(), task);
    }

    public Task getById(Long id)
    {
        return taskMap.get(id);
    }

    public Collection<Task> getAllTask()
    {
        return taskMap.values();
    }

}
