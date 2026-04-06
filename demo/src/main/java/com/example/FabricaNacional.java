package com.example;

public class FabricaNacional implements FabricaAbstrata {

    @Override
    public Pagamento createPagamento() {
        return new PagamentoNacional();
    }

    @Override
    public Entrega createEntrega() {
        return new EntregaNacional();
    }
}
