/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.bean;

import java.util.Objects;

/**
 *
 * @author Aluno
 */
public class Receita {
    private int id;
    private String rendimento;
    private String previsaoFim;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRendimento() {
        return rendimento;
    }

    public void setRendimento(String rendimento) {
        this.rendimento = rendimento;
    }

    public String getPrevisaoFim() {
        return previsaoFim;
    }

    public void setPrevisaoFim(String previsaoFim) {
        this.previsaoFim = previsaoFim;
    }
    
    @Override
    public String toString() {
        return rendimento;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Receita r = (Receita) obj;
        return this.id == r.id;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
