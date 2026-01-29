package app;

public class UserRepository {

    private final User[] users = new User[10]; // array fixo (mock)
    private int total = 0;

    public boolean existsByEmail(String email) {
        for (int i = 0; i < total; i++) {
            if (users[i].email().equals(email)) {
                return true;
            }
        }
        return false;
    }

    public void save(User user) {
        if (total < users.length) {
            users[total] = user;
            total++;
        }
    }

    public User findByEmail(String email) {
        for (int i = 0; i < total; i++) {
            if (users[i].email().equals(email)) {
                return users[i];
            }
        }
        return null;
    }

    // útil para testes
    public int count() {
        return total;
    }
}
