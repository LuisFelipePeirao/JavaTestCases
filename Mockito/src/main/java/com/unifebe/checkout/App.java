package com.unifebe.checkout;

import com.unifebe.checkout.dominio.CheckoutService;
import com.unifebe.checkout.dominio.Resultado;
import com.unifebe.checkout.infra.NotificadorConsole;
import com.unifebe.checkout.infra.PagamentoGatewayFake;
import com.unifebe.checkout.portas.Notificador;
import com.unifebe.checkout.portas.PagamentoGateway;

public class App {

    public static void main(String[] args) {
        PagamentoGateway pagamento = new PagamentoGatewayFake();
        Notificador notificador = new NotificadorConsole();

        CheckoutService service = new CheckoutService(pagamento, notificador);

        Resultado r1 = service.checkout(5000, "ana@email.com");
        System.out.println("Resultado 1: " + r1);

        Resultado r2 = service.checkout(15000, "ana@email.com");
        System.out.println("Resultado 2: " + r2);
    }
}
