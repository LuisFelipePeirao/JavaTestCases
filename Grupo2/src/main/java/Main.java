import javax.swing.JOptionPane;
import java.util.LinkedHashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        // 3 livros estáticos
        Map<String, Livro> livros = new LinkedHashMap<>();
        livros.put("L1", new Livro("L1", "Clean Code"));
        livros.put("L2", new Livro("L2", "Effective Java"));
        livros.put("L3", new Livro("L3", "Java: Como Programar"));

        // 3 usuários estáticos (2 normais + 1 inadimplente)
        Map<String, Usuario> usuarios = new LinkedHashMap<>();
        usuarios.put("U1", new Usuario("U1", "Ana", false));
        usuarios.put("U2", new Usuario("U2", "Bruno", false));
        usuarios.put("U3", new Usuario("U3", "Carla", true)); // inadimplente

        EmprestimoService service = new EmprestimoService();

        int opcao = -1;
        do {
            String input = JOptionPane.showInputDialog(
                    "MENU\n\n" +
                    "1 - Listar livros\n" +
                    "2 - Listar usuários\n" +
                    "3 - Alugar livro\n" +
                    "4 - Devolver livro\n" +
                    "0 - Sair\n\n" +
                    "Escolha:"
            );

            if (input == null) break; // cancel

            try {
                opcao = Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Digite um número válido.");
                continue;
            }

            switch (opcao) {
                case 1 -> JOptionPane.showMessageDialog(null, listarLivros(livros));
                case 2 -> JOptionPane.showMessageDialog(null, listarUsuarios(usuarios));
                case 3 -> alugarFluxo(service, usuarios, livros);
                case 4 -> devolverFluxo(service, usuarios, livros);
                case 0 -> JOptionPane.showMessageDialog(null, "Encerrando...");
                default -> JOptionPane.showMessageDialog(null, "Opção inválida.");
            }

        } while (opcao != 0);
    }

    private static void alugarFluxo(EmprestimoService service, Map<String, Usuario> usuarios, Map<String, Livro> livros) {
        String idUsuario = JOptionPane.showInputDialog("Informe o ID do usuário (ex: U1, U2, U3):");
        if (idUsuario == null) return;

        String codLivro = JOptionPane.showInputDialog("Informe o código do livro (ex: L1, L2, L3):");
        if (codLivro == null) return;

        ResultadoEmprestimo r = service.alugar(usuarios, livros, idUsuario.trim().toUpperCase(), codLivro.trim().toUpperCase());

        JOptionPane.showMessageDialog(null,
                "Sucesso: " + r.isSucesso() + "\n" +
                "Mensagem: " + r.getMensagem()
        );
    }

    private static void devolverFluxo(EmprestimoService service, Map<String, Usuario> usuarios, Map<String, Livro> livros) {
        String idUsuario = JOptionPane.showInputDialog("Informe o ID do usuário para devolver (ex: U1, U2, U3):");
        if (idUsuario == null) return;

        String codLivro = JOptionPane.showInputDialog("Informe o código do livro para devolver (ex: L1, L2, L3):");
        if (codLivro == null) return;

        ResultadoEmprestimo r = service.devolver(usuarios, livros, idUsuario.trim().toUpperCase(), codLivro.trim().toUpperCase());

        JOptionPane.showMessageDialog(null,
                "Sucesso: " + r.isSucesso() + "\n" +
                "Mensagem: " + r.getMensagem()
        );
    }

    private static String listarLivros(Map<String, Livro> livros) {
        StringBuilder sb = new StringBuilder("LIVROS\n\n");
        for (Livro l : livros.values()) sb.append(l).append("\n");
        return sb.toString();
    }

    private static String listarUsuarios(Map<String, Usuario> usuarios) {
        StringBuilder sb = new StringBuilder("USUÁRIOS\n\n");
        for (Usuario u : usuarios.values()) sb.append(u).append("\n");
        return sb.toString();
    }
}
