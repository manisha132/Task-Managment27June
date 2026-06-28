package Task.Managment23June.Controller;

import Task.Managment23June.DTO.CreateUserRequest;
import Task.Managment23June.Model.User;
import Task.Managment23June.Service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(
            UserService userService) {

        this.userService = userService;
    }

    @PostMapping
    public User createUser(
            @RequestBody
            CreateUserRequest request) {

        return userService.createUser(
                request);
    }
}
