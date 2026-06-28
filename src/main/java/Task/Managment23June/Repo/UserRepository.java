package Task.Managment23June.Repo;

import Task.Managment23June.Model.User;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
@Repository
public class UserRepository {

    private final Map<Long, User> userMap = new ConcurrentHashMap<>();

    public void save(User user)
    {
        userMap.put(user.getId(),user);
    }

    public User findById(Long id)
    {
        return userMap.get(id);
    }

    public Collection<User> getAllUser()
    {
        return userMap.values();
    }
}
