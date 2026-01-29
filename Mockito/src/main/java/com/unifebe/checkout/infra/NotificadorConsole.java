package com.unifebe.checkout.infra;

import com.unifebe.checkout.portas.Notificador;

public class NotificadorConsole implements Notificador {

    @Override
    public void enviarConfirmacao(String email, int centavos) {
        System.out.println("Confirmação enviada para " + email + " (valor: " + centavos + " centavos)");
    }
}
