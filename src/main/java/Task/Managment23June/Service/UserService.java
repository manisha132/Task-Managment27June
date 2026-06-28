package Task.Managment23June.Service;

import Task.Managment23June.DTO.CreateUserRequest;
import Task.Managment23June.Model.User;
import Task.Managment23June.Repo.TaskRepository;
import Task.Managment23June.Repo.UserRepository;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {
    private final UserRepository repository;

    private final AtomicLong idGenerator =
            new AtomicLong(1);

    public UserService(UserRepository repository) {

        this.repository = repository;
    }

    public User createUser(CreateUserRequest request) {

        User user =
                new User(
                        idGenerator.getAndIncrement(),
                        request.getName(),
                        request.getEmail()
                );

        repository.save(user);

        return user;
    }

}
