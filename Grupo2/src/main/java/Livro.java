public class Livro {
    private final String codigo;
    private final String titulo;
    private boolean disponivel;

    public Livro(String codigo, String titulo) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.disponivel = true;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public String toString() {
        return codigo + " - " + titulo + " (" + (disponivel ? "DISPONÍVEL" : "INDISPONÍVEL") + ")";
    }
}
