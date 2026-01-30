public class Usuario {
    private final String id;
    private final String nome;
    private final boolean inadimplente;
    private int emprestimosAtivos;

    public Usuario(String id, String nome, boolean inadimplente) {
        this.id = id;
        this.nome = nome;
        this.inadimplente = inadimplente;
        this.emprestimosAtivos = 0;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public boolean isInadimplente() {
        return inadimplente;
    }

    public int getEmprestimosAtivos() {
        return emprestimosAtivos;
    }

    public void incrementarEmprestimos() {
        emprestimosAtivos++;
    }

    public void decrementarEmprestimos() {
        if (emprestimosAtivos > 0) emprestimosAtivos--;
    }

    @Override
    public String toString() {
        return id + " - " + nome +
                (inadimplente ? " (INADIMPLENTE)" : "") +
                " | empréstimos ativos: " + emprestimosAtivos;
    }
}
