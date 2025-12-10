/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.bean;

/**
 *
 * @author lousl
 */
public class MateriaPrimaReceita {
    private Receita receita;
    private MateriaPrima materiaPrima;
    private double qtd_necessaria;

    public Receita getReceita() {
        return receita;
    }

    public void setReceita(Receita receita) {
        this.receita = receita;
    }

    public MateriaPrima getMateriaPrima() {
        return materiaPrima;
    }

    public void setMateriaPrima(MateriaPrima materiaPrima) {
        this.materiaPrima = materiaPrima;
    }

    public double getQtd_necessaria() {
        return qtd_necessaria;
    }

    public void setQtd_necessaria(double qtd_necessaria) {
        this.qtd_necessaria = qtd_necessaria;
    }
    
    
    
    
}
