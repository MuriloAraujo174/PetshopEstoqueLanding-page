package dao;

import beans.Produto;
import conection.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BuscarPorProdutos {
    
    private Conexao conex;
    private Connection conn;
    
    BuscarPorProdutos() {
        this.conex = new Conexao();
        this.conn = this.conex.getConection();
    }
    
    
    public List<Produto> lista() {
        String sql = "select * from produto";
        
        try {
            PreparedStatement st = this.conn.prepareStatement(sql);
            
             ResultSet rs = st.executeQuery();
            
            List<Produto> lista = new ArrayList<>();
            
            while(rs.next()) {
                Produto produto = new Produto();
                produto.setNome(rs.getString("nome"));
                produto.setQuantidade(rs.getInt("quant_ent"));
                produto.setValor(rs.getDouble("preco"));
                
                lista.add(produto);
            }
            
            return lista;
            
        } catch (Exception ex) {
            Logger.getLogger(BuscarPorProdutos.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
        
    }

    public List<Produto> listar2 () {
        
        String sql = "select * from produto where nome = ?";
        
        try {
            PreparedStatement st = this.conn.prepareStatement(sql);
            
            ResultSet rs = st.executeQuery();
            
            List<Produto> lista2 = new ArrayList<>();
            
            while(rs.next()) {
                Produto produto = new Produto();
                produto.setNome(rs.getString("nome"));
                produto.setQuantidade(rs.getInt("quant_ent"));
                produto.setValor(rs.getDouble("preco"));
                
                lista2.add(produto);
            }
            
            return lista2;
            
        } catch (Exception ex) {
            Logger.getLogger(BuscarPorProdutos.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
        
    }
    
    public List<Produto> listar3(String FiltroName) {
        String sql = "select * from produto where nome like ?";
        
        try {
            PreparedStatement st = this.conn.prepareStatement(sql);
            
            st.setString(1, "%" + FiltroName + "%");
            ResultSet rs = st.executeQuery();
            
            List<Produto> lista3 = new ArrayList<>();
            
            while (rs.next()) {
                Produto produto = new Produto();
                produto.setNome(rs.getString("nome"));
                produto.setQuantidade(rs.getInt("quant_ent"));
                produto.setValor(rs.getDouble("preco"));
                
                lista3.add(produto);
                
            }
            
            return lista3;
            
        } catch (Exception ex) {
             Logger.getLogger(BuscarPorProdutos.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
        
    }
}
