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
import model.bean.MateriaPrima;

/**
 *
 * @author lousl
 */
public class MateriaPrimaDAO {
    public void create(MateriaPrima mp) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "INSERT INTO materia_prima(nome_mp, descricao_mp, un_medida_mp, qtd_estoque_mp, custo_un_mp, id_fornecedor) VALUES (?,?,?,?,?,?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, mp.getNome());
            stmt.setString(2, mp.getDescricao());
            stmt.setDouble(3, mp.getUnidadeMedida());
            stmt.setInt(4, mp.getQuantidadeEstoque());
            stmt.setDouble(5, mp.getCustoUnidade());
            // Definição do valor do id de Produto (fk)
            stmt.setInt(6, mp.getFornecedor(). getId());
            
            // Executar a query
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Materia-prima cadastrada com sucesso!");            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Materia-prima. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public ArrayList<MateriaPrima> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<MateriaPrima> listaMateriasPrimas = new ArrayList();
        
        try {
            String query = "SELECT * FROM materia_prima";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()) {
                MateriaPrima mp = new MateriaPrima();
                mp.setId(rs.getInt("id_materia_prima"));
                mp.setNome(rs.getString("nome_mp"));
                mp.setDescricao(rs.getString("descricao_mp"));
                mp.setUnidadeMedida(rs.getDouble("un_medida_mp"));
                mp.setQuantidadeEstoque(rs.getInt("qtd_estoque_mp"));
                mp.setCustoUnidade(rs.getDouble("custo_un_mp"));
                
                Fornecedor f = new FornecedorDAO().read(rs.getInt("id_fornecedor"));
                mp.setFornecedor(f);
                
                listaMateriasPrimas.add(mp);
            }
            
            return listaMateriasPrimas;
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar materias-primas. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public MateriaPrima read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String query = "SELECT * FROM materia_prima WHERE id_materia_prima = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if(rs.next()) {
                MateriaPrima mp = new MateriaPrima();
                mp.setId(rs.getInt("id_materia_prima"));
                mp.setNome(rs.getString("nome_mp"));
                mp.setDescricao(rs.getString("descricao_mp"));
                mp.setUnidadeMedida(rs.getDouble("un_medida_mp"));
                mp.setQuantidadeEstoque(rs.getInt("qtd_estoque_mp"));
                mp.setCustoUnidade(rs.getDouble("custo_un_mp"));
                Fornecedor f = new FornecedorDAO().read(rs.getInt("id_fornecedor"));
                mp.setFornecedor(f);
                
                return mp;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Materia-prima. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public void update(MateriaPrima mp) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "UPDATE materia_prima "
                    + "SET nome_mp = ?, descricao_mp = ?, un_medida_mp = ?, qtd_estoque_mp = ?, custo_un_mp = ?, id_fornecedor = ? "
                    + "WHERE id_materia_prima = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, mp.getNome());
            stmt.setString(2, mp.getDescricao());
            stmt.setDouble(3, mp.getUnidadeMedida());
            stmt.setInt(4, mp.getQuantidadeEstoque());
            stmt.setDouble(5, mp.getCustoUnidade());
            // Definição do valor do id de Produto (fk)
            stmt.setInt(6, mp.getFornecedor().getId());
            
            stmt.setInt(7, mp.getId());
            
            // Executar a query
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Materia_prima editada com sucesso!");            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Materia-prima. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public void destroy(MateriaPrima mp) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "DELETE FROM materia_prima WHERE id_materia_prima = ?";
            stmt = con.prepareStatement(query);            
            stmt.setInt(1, mp.getId());
            
            // Executar a query
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Materia-prima excluída com sucesso!");            
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Materia-prima. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
