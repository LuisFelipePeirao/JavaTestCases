package app;

public class PasswordResetService {

    public record Result(boolean success, String message) {}

    private final String[] sentEmails = new String[10];
    private int totalSent = 0;

    private final UserRepository repo;

    public PasswordResetService(UserRepository repo) {
        this.repo = repo;
    }

    public Result requestPasswordReset(String email) {
        if (!repo.existsByEmail(email)) {
            return new Result(false, "Email não encontrado");
        }

        // simula envio de email
        sentEmails[totalSent] = email;
        totalSent++;

        return new Result(true, "Verifique seu email para instruções");
    }

    public boolean wasEmailSentTo(String email) {
        for (int i = 0; i < totalSent; i++) {
            if (sentEmails[i].equals(email)) {
                return true;
            }
        }
        return false;
    }
}
