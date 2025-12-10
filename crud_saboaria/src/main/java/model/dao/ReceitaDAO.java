/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Receita;



/**
 *
 * @author Aluno
 */
public class ReceitaDAO {
    public void create(Receita r) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "INSERT INTO receita (rendimento_rec,previsao_fim_rec) VALUES (?,?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, r.getRendimento());
            stmt.setString(2, r.getPrevisaoFim());
        
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Receita cadastrada com sucesso!");
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar receita. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public ArrayList<Receita> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Receita> listaReceitas = new ArrayList();
        
        try {
            String query = "SELECT * FROM receita";
            stmt = con.prepareCall(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()) {
                Receita r = new Receita();
                r.setId(rs.getInt("id_receita"));
                r.setRendimento(rs.getString("rendimento_rec"));
                r.setPrevisaoFim(rs.getString("previsao_fim_rec"));
                
                listaReceitas.add(r);
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar receita. Erro " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return listaReceitas;
    }
    
    public Receita read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String query = "SELECT * FROM receita WHERE id_receita = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if(rs.next()) {
                Receita r = new Receita();
                r.setId(rs.getInt("id_receita"));
                r.setRendimento(rs.getString("rendimento_rec"));
                r.setPrevisaoFim(rs.getString("previsao_fim_rec"));
                
                return r;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar receita. Erro " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public void update(Receita r) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "UPDATE receita SET rendimento_rec = ?, previsao_fim_rec = ? WHERE id_receita = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, r.getRendimento());
            stmt.setString(2, r.getPrevisaoFim());
            stmt.setInt(3, r.getId());
        
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Receita atualizada com sucesso!");
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar receita. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
        public void destroy (Receita r) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "DELETE FROM receita WHERE id_receita = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, r.getId());
        
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Receita excluida com sucesso!");
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir receita. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
