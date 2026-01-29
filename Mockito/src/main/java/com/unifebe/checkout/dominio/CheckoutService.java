package com.unifebe.checkout.dominio;

import com.unifebe.checkout.portas.Notificador;
import com.unifebe.checkout.portas.PagamentoGateway;

public class CheckoutService {

    private final PagamentoGateway pagamento;
    private final Notificador notificador;

    public CheckoutService(PagamentoGateway pagamento, Notificador notificador) {
        this.pagamento = pagamento;
        this.notificador = notificador;
    }

    public Resultado checkout(int centavos, String email) {
        if (centavos <= 0) throw new IllegalArgumentException("Valor inválido");
        if (email == null || !email.contains("@")) throw new IllegalArgumentException("Email inválido");

        boolean aprovado = pagamento.cobrar(centavos, email);

        if (aprovado) {
            notificador.enviarConfirmacao(email, centavos);
            return Resultado.OK;
        }
        return Resultado.RECUSADO;
    }
}
