package app;

public class AuthService {

    public record Result(boolean success, String message, String redirect) {}

    private final UserRepository repo;

    public AuthService(UserRepository repo) {
        this.repo = repo;
    }

    public Result register(String name, String email, String password) {
        if (repo.existsByEmail(email)) {
            return new Result(false, "Email já cadastrado", null);
        }

        repo.save(new User(name, email, password));
        return new Result(true, "Cadastro realizado com sucesso", null);
    }

    public Result login(String email, String password) {
        User user = repo.findByEmail(email);

        if (user == null || !user.password().equals(password)) {
            return new Result(false, "Credenciais inválidas", null);
        }

        return new Result(true, "Login realizado com sucesso", "/home");
    }
}
