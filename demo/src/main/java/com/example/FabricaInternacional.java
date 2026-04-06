package com.example;

public class FabricaInternacional implements FabricaAbstrata {

    @Override
    public Pagamento createPagamento() {
        return new PagamentoInternacional();
    }

    @Override
    public Entrega createEntrega() {
        return new EntregaInternacional();
    }
}
