package dao;

import conection.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ListagemDeProdutosDAO {
    private Conexao conex;
    private Connection conn;
    
    public void  ListagemDeProdutosDAO() {
        this.conex = new Conexao();
        this.conn = conex.getConection();
    }
    
    public void listaProdutosRalatorio() {
        
        String sql = "SELECT * FROM produto";
        
        try {
            PreparedStatement st = this.conn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            
            while(rs.next()) {
                System.out.println(
                        rs.getString("nome") + " - " +
                        rs.getInt("quant_ent") + " - " +
                        rs.getDouble("preco")
                );
            }
            
            rs.close();
            st.close();
            
        } catch (Exception e) {
        }
    }
}
