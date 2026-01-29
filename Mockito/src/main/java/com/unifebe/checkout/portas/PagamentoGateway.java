package com.unifebe.checkout.portas;

public interface PagamentoGateway {
    boolean cobrar(int centavos, String email);
}
