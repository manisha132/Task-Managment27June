package Task.Managment23June.DTO;

import Task.Managment23June.Model.TaskPriority;

public class CreateTaskRequest {
    private String task;
    private String description;
    private TaskPriority priority;

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public void setPriority(TaskPriority priority) {
        this.priority = priority;
    }
}
