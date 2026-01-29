package bdd;

import app.*;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;

import static org.junit.Assert.*;


public class StepDefinitions {

    // Repositório baseado em ARRAY (mock)
    private final UserRepository repo = new UserRepository();

    // Serviços que usam o repositório
    private final AuthService authService = new AuthService(repo);
    private final PasswordResetService resetService = new PasswordResetService(repo);

    // Variáveis para guardar resultado da última ação
    private boolean ultimoResultado;
    private String ultimaMensagem;
    private String ultimoRedirect;

    // Para o cenário 1 (dados válidos)
    private final String nomeValido = "Fulano da Silva";
    private final String emailValido = "fulano@example.com";
    private final String senhaValida = "senha123";

    // =========================
    // Cenário 1 - Cadastro OK
    // =========================
    @Dado("que o usuário não está cadastrado no sistema")
    public void usuario_nao_cadastrado() {
        assertFalse(repo.existsByEmail(emailValido));
    }

    @Quando("o usuário submete os dados válidos: nome, email e senha")
    public void submete_dados_validos() {
        var result = authService.register(nomeValido, emailValido, senhaValida);
        ultimoResultado = result.success();
        ultimaMensagem = result.message();
        ultimoRedirect = result.redirect();
    }

    @Entao("o sistema cria o usuário com sucesso")
    public void sistema_cria_usuario() {
        assertTrue(ultimoResultado);
        assertTrue(repo.existsByEmail(emailValido));
    }

    // =========================
    // Cenário 2 - Email já existe
    // =========================
    @Dado("que já existe um usuário cadastrado com email {string}")
    public void existe_usuario_com_email(String emailExistente) {
        // Usa cadastro normal para popular o ARRAY (mockado)
        var r = authService.register("Usuario Mock", emailExistente, "qualquer123");
        assertTrue(r.success());
        assertTrue(repo.existsByEmail(emailExistente));
    }

    @Quando("o usuário tenta cadastrar com o mesmo email")
    public void tenta_cadastrar_mesmo_email() {
        var result = authService.register("Outro", "teste@example.com", "novaSenha");
        ultimoResultado = result.success();
        ultimaMensagem = result.message();
        ultimoRedirect = result.redirect();
    }

    @Entao("o sistema rejeita o cadastro")
    public void rejeita_cadastro() {
        assertFalse(ultimoResultado);
    }

    // =========================
    // Cenário 3 - Login OK
    // =========================
    @Dado("que existe um usuário cadastrado com email {string} e senha {string}")
    public void existe_usuario_email_senha(String email, String senha) {
        var r = authService.register("Teste", email, senha);
        assertTrue(r.success());
        assertTrue(repo.existsByEmail(email));
    }

    @Quando("o usuário tentar fazer login com esses dados")
    public void login_com_dados_corretos() {
        var result = authService.login("teste@example.com", "senha123");
        ultimoResultado = result.success();
        ultimaMensagem = result.message();
        ultimoRedirect = result.redirect();
    }

    @Entao("o sistema autentica o usuário")
    public void autentica_usuario() {
        assertTrue(ultimoResultado);
    }

    @Entao("redireciona para a página inicial")
    public void redireciona_home() {
        assertEquals("/home", ultimoRedirect);
    }

    // =========================
    // Cenário 4 - Login senha incorreta
    // =========================
    @Quando("o usuário tentar fazer login com senha {string}")
    public void login_com_senha_incorreta(String senhaInformada) {
        var result = authService.login("teste@example.com", senhaInformada);
        ultimoResultado = result.success();
        ultimaMensagem = result.message();
        ultimoRedirect = result.redirect();
    }

    @Entao("o sistema não autentica o usuário")
    public void nao_autentica() {
        assertFalse(ultimoResultado);
        assertNull(ultimoRedirect);
    }

    // =========================
    // Cenário 5 - Recuperação de senha
    // =========================
    @Dado("que o usuário esqueceu a senha")
    public void usuario_esqueceu_senha() {
        // Contexto do cenário (sem ação específica)
        // Você pode deixar vazio ou colocar um assert simbólico:
        assertTrue(true);
    }

    @Quando("ele solicita recuperação de senha com email válido")
    public void solicita_recuperacao_email_valido() {
        // garante que o email válido exista no array
        authService.register("Teste", "teste@example.com", "senha123");

        var result = resetService.requestPasswordReset("teste@example.com");
        ultimoResultado = result.success();
        ultimaMensagem = result.message();
    }

    @Entao("o sistema envia instruções para o email informado")
    public void envia_instrucoes() {
        assertTrue(ultimoResultado);
        assertTrue(resetService.wasEmailSentTo("teste@example.com"));
    }

    // =========================
    // Passo compartilhado
    // =========================
    @Entao("exibe mensagem {string}")
    public void exibe_mensagem(String msg) {
        assertEquals(msg, ultimaMensagem);
    }
}