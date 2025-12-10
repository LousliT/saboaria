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
import model.bean.Fornecedor;

/**
 *
 * @author Aluno
 */
public class FornecedorDAO {
    public void create(Fornecedor f) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "INSERT INTO fornecedor(nome_for,cnpj_for,telefone_for,email_for) VALUES(?,?,?,?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, f.getNome());
            stmt.setString(2,f.getCnpj());
            stmt.setString(3,f.getTelefone());
            stmt.setString(4,f.getEmail());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Fornecedor cadastrado com sucesso!");
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar fornecedor. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public ArrayList<Fornecedor> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Fornecedor> listaFornecedores = new ArrayList();
        
        try {
            String query = "SELECT * FROM fornecedor";
            stmt = con.prepareCall(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()) {
                Fornecedor f = new Fornecedor();
                f.setId(rs.getInt("id_fornecedor"));
                f.setNome(rs.getString("nome_for"));
                f.setCnpj(rs.getString("cnpj_for"));
                f.setTelefone(rs.getString("telefone_for"));
                f.setEmail(rs.getString("email_for"));
                
                listaFornecedores.add(f);
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar fornecedor. Erro " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return listaFornecedores;
    }
    
    public Fornecedor read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String query = "SELECT * FROM fornecedor WHERE id_fornecedor = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if(rs.next()) {
                Fornecedor f = new Fornecedor();
                f.setId(rs.getInt("id_fornecedor"));
                f.setNome(rs.getString("nome_for"));
                f.setCnpj(rs.getString("cnpj_for"));
                f.setTelefone(rs.getString("telefone_for"));
                f.setEmail(rs.getString("email_for"));
                
                return f;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar fornecedor. Erro " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
        
    }
    
    public void update(Fornecedor f) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "UPDATE fornecedor SET nome_for = ?, cnpj_for = ?, telefone_for = ?, email_for = ? WHERE id_fornecedor = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, f.getNome());
            stmt.setString(2,f.getCnpj());
            stmt.setString(3,f.getTelefone());
            stmt.setString(4,f.getEmail());
            stmt.setInt(5, f.getId());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Fornecedor atualizado com sucesso!");
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao atualizar fornecedor. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
        public void destroy(Fornecedor f) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "DELETE FROM fornecedor WHERE id_fornecedor = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, f.getId());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Fornecedor excluido com sucesso!");
        }
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir fornecedor. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
