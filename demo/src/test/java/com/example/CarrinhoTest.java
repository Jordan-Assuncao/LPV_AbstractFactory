package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarrinhoTest {

    @Test
    void deveCalcularEntregaNacional() {
        FabricaAbstrata fabrica = new FabricaNacional();
        Carrinho carrinho = new Carrinho(fabrica);
        assertEquals("Entrega nacional calculada", carrinho.calcularEntrega());
    }

    @Test
    void deveCalcularEntregaInternacional() {
        FabricaAbstrata fabrica = new FabricaInternacional();
        Carrinho carrinho = new Carrinho(fabrica);
        assertEquals("Entrega internacional calculada", carrinho.calcularEntrega());
    }

    @Test
    void deveProcessarPagamentoNacional() {
        FabricaAbstrata fabrica = new FabricaNacional();
        Carrinho carrinho = new Carrinho(fabrica);
        assertEquals("Pagamento em reais processado", carrinho.processarPagamento());
    }

    @Test
    void deveProcessarPagamentoInternacional() {
        FabricaAbstrata fabrica = new FabricaInternacional();
        Carrinho carrinho = new Carrinho(fabrica);
        assertEquals("Pagamento em dólar processado", carrinho.processarPagamento());
    }
}
