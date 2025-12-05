/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import beans.Produto;
import conection.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author anton
 */
public class CadastroDeProdutosDAO {
    
    private Conexao conex;
    private Connection conn;
    
    String sql = "insert into produto (nome, quant_ent, preco) values (?, ?, ?)";
    
    public CadastroDeProdutosDAO() {
        this.conex = new Conexao();
        this.conn = this.conex.getConection();
    }
    
    public void cadastro(Produto produto) {
        try {
            PreparedStatement st = this.conn.prepareStatement(sql);
            
            st.setString(1, produto.getNome());
            st.setInt(2, produto.getQuantidade());
            st.setDouble(3, produto.getValor());
            
            st.executeUpdate();
            
            
        } catch (Exception e) {
        }
    }
    
}
