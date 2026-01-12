import java.util.ArrayList;

public class HostelSystem {

    private static ArrayList<User> users = new ArrayList<>();

    public HostelSystem() {
        if (users.isEmpty()) {
            users.add(new User("admin", "123", "Admin"));
            users.add(new User("student1", "111", "Student"));
        }
    }

    public User verifyUser(String role, String username, String password) {
        for (User u : users) {
            if (u.getRole().equals(role) &&
                u.getUsername().equals(username) &&
                u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    public boolean usernameExists(String username) {
        for (User u : users) {
            if (u.getUsername().equals(username)) {
                return true;
            }
        }
        return false;
    }

    public void addUser(User user) {
        users.add(user);
    }
}
