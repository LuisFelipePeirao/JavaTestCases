import java.util.Map;

public class EmprestimoService {

    private final int LIMITE_EMPRESTIMOS = 2;

    public ResultadoEmprestimo alugar(Map<String, Usuario> usuarios, Map<String, Livro> livros,
                                      String idUsuario, String codigoLivro) {

        Usuario usuario = usuarios.get(idUsuario);
        if (usuario == null) {
            return new ResultadoEmprestimo(false, "Usuário não cadastrado");
        }

        if (usuario.isInadimplente()) {
            return new ResultadoEmprestimo(false, "Usuário com pendências");
        }

        if (usuario.getEmprestimosAtivos() >= LIMITE_EMPRESTIMOS) {
            return new ResultadoEmprestimo(false, "Limite de aluguel atingido");
        }

        Livro livro = livros.get(codigoLivro);
        if (livro == null) {
            return new ResultadoEmprestimo(false, "Livro não cadastrado");
        }

        if (!livro.isDisponivel()) {
            return new ResultadoEmprestimo(false, "Livro indisponível para aluguel");
        }

        // efetiva empréstimo
        livro.setDisponivel(false);
        usuario.incrementarEmprestimos();

        return new ResultadoEmprestimo(true, "Livro alugado com sucesso");
    }

    public ResultadoEmprestimo devolver(Map<String, Usuario> usuarios, Map<String, Livro> livros,
                                        String idUsuario, String codigoLivro) {

        Usuario usuario = usuarios.get(idUsuario);
        if (usuario == null) {
            return new ResultadoEmprestimo(false, "Usuário não cadastrado");
        }

        Livro livro = livros.get(codigoLivro);
        if (livro == null) {
            return new ResultadoEmprestimo(false, "Livro não cadastrado");
        }

        if (livro.isDisponivel()) {
            return new ResultadoEmprestimo(false, "Este livro já está disponível (não consta como alugado)");
        }

        // devolve (simplificado: não estamos rastreando "qual usuário pegou qual livro")
        livro.setDisponivel(true);
        usuario.decrementarEmprestimos();

        return new ResultadoEmprestimo(true, "Livro devolvido com sucesso");
    }
}
