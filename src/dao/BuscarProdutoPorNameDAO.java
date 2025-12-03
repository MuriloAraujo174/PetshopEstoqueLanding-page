package dao;

import conection.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class BuscarProdutoPorNameDAO {
    private Conexao conex;
    private Connection conn;
    
    public void BuscarProdutoPorNameDAO() {
        this.conex = new Conexao();
        this.conn = this.conex.getConection();
    }
    
    public int buscarIDProdutoPorName(String nomeProduto) {
        
        String sql = "select id_produto from produto where nome = ?";
        
        try {
            
            PreparedStatement st = this.conn.prepareStatement(sql);
            
            st.setString(1, nomeProduto);
            
            ResultSet rs = st.executeQuery();
            
            if(rs.next()) {
                return rs.getInt("id_produto");
            }
            
        } catch (Exception ex) {
            Logger.getLogger(BuscarProdutoPorNameDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
        
        return -1;
        
    }
    
}
