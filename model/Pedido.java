package model;

import java.util.List;

public class Pedido {
    private static int proximoNumero = 1;

    private int numero;
    private String bairro;
    private double taxaEntrega;
    private String itens;

    public Pedido() {        
    }

    public Pedido(String bairro, double taxaEntrega) {
        this.numero = proximoNumero;
        this.bairro = bairro;
        this.taxaEntrega = taxaEntrega;
        this.itens = "";
    }

    public double calcularTotalPizzas() {
        double total = 0;
        //for (ItemPedido item : itens) {
        //    total += item.calcularSubtotal();
        //}
        return total;
    }

    public double calcularTotal() {
        return calcularTotalPizzas() + taxaEntrega;
    }

    public int getNumero() {
        return numero;
    }

    public String getBairro() {
        return bairro;
    }

    public double getTaxaEntrega() {
        return taxaEntrega;
    }

    public String getItens() {
        return itens;
    }
}
