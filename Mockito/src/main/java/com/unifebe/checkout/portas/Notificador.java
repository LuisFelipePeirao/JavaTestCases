package com.unifebe.checkout.portas;

public interface Notificador {
    void enviarConfirmacao(String email, int centavos);
}
