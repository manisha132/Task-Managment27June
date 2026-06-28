package Task.Managment23June.DTO;

import Task.Managment23June.Model.TaskPriority;
import Task.Managment23June.Model.TaskStatus;

public class UpdateStatusRequest {
    private TaskStatus status;

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }
}
