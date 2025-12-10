/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.bean;

/**
 *
 * @author lousl
 */
public class MateriaPrima {
    private int id;
    private String nome;
    private String descricao;
    private double unidadeMedida;
    private int quantidadeEstoque;
    private double custoUnidade;
    
    private Fornecedor fornecedor;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getUnidadeMedida() {
        return unidadeMedida;
    }

    public void setUnidadeMedida(double unidadeMedida) {
        this.unidadeMedida = unidadeMedida;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public double getCustoUnidade() {
        return custoUnidade;
    }

    public void setCustoUnidade(double custoUnidade) {
        this.custoUnidade = custoUnidade;
    }

    public Fornecedor getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(Fornecedor fornecedor) {
        this.fornecedor = fornecedor;
    }
    
}
