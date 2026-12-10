package model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private static int proximoNumero = 1;

    private int numero;
    private String bairro;
    private double taxaEntrega;
    private List<ItemPedido> itens;

    public Pedido() {
        this.itens = new ArrayList<>();
    }

    public Pedido(String bairro, double taxaEntrega) {
        this.numero = proximoNumero;
        this.bairro = bairro;
        this.taxaEntrega = taxaEntrega;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(ItemPedido item) {
        itens.add(item);
    }

    public double calcularTotalPizzas() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.calcularSubtotal();
        }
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

    public List<ItemPedido> getItens() {
        return itens;
    }
}
