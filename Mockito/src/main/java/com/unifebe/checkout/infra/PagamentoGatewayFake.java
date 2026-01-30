package com.unifebe.checkout.infra;

import com.unifebe.checkout.portas.PagamentoGateway;

public class PagamentoGatewayFake implements PagamentoGateway {

    @Override
    public boolean cobrar(int centavos, String email) {
        // Regra fake só pra demo: aprova até R$ 100,00
        return centavos <= 10_000;
    }
}
