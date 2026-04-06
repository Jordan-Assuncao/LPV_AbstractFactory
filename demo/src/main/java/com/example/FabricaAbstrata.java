package com.example;

public interface FabricaAbstrata {
    Pagamento createPagamento();
    Entrega createEntrega();
}
