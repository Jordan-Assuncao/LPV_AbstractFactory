package com.example;

public class Carrinho {

    private Pagamento pagamento;
    private Entrega entrega;

    public Carrinho(FabricaAbstrata fabrica) {
        this.pagamento = fabrica.createPagamento();
        this.entrega = fabrica.createEntrega();
    }

    public String processarPagamento() {
        return this.pagamento.processar();
    }

    public String calcularEntrega() {
        return this.entrega.calcular();
    }
}