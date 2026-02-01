import java.util.ArrayList;
import java.util.List;

public class UserManager {
    private List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }

    public void removeUser(String email) {
        users.removeIf(u -> u.email.equals(email));
    }

    public void updateUser(String email, String newName, String newRole) {
        for (User u : users) {
            if (u.email.equals(email)) {
                u.name = newName;
                u.role = newRole;
                return;
            }
        }
    }

    public List<User> getUsers() {
        return users;
    }
}