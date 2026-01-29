package com.unifebe.checkout.dominio;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.unifebe.checkout.portas.Notificador;
import com.unifebe.checkout.portas.PagamentoGateway;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CheckoutServiceTest {

    @Mock
    PagamentoGateway pagamento;

    @Mock
    Notificador notificador;

    @InjectMocks
    CheckoutService service;

    @Test
    void deveAprovarEEnviarConfirmacao() {
        when(pagamento.cobrar(5000, "ana@email.com")).thenReturn(true);

        Resultado resultado = service.checkout(5000, "ana@email.com");

        assertEquals(Resultado.OK, resultado);
        verify(notificador).enviarConfirmacao("ana@email.com", 5000);
    }

    @Test
    void deveRecusarENaoEnviarConfirmacao() {
        when(pagamento.cobrar(5000, "ana@email.com")).thenReturn(false);

        Resultado resultado = service.checkout(5000, "ana@email.com");

        assertEquals(Resultado.RECUSADO, resultado);
        verify(notificador, never()).enviarConfirmacao(anyString(), anyInt());
    }

    @Test
    void deveFalharSeValorInvalido() {
        assertThrows(IllegalArgumentException.class, () -> service.checkout(0, "ana@email.com"));
        verifyNoInteractions(pagamento, notificador);
    }

    @Test
    void deveFalharSeEmailInvalido() {
        assertThrows(IllegalArgumentException.class, () -> service.checkout(5000, "anaemail.com"));
        verifyNoInteractions(pagamento, notificador);
    }
}
