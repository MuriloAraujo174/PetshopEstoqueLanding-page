/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package beans;

/**
 *
 * @author anton
 */
public non-sealed class Produto extends Person{
    private int quantidade, id;
    private Double valor;

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }
    
    public String toString() {
        return "Produtos { " + 
                "Nome = " + getNome() + " | " +
                "Quantidade = " + quantidade + " | " +
                "Valor = " + valor + " }" + "\n";
    }
}
