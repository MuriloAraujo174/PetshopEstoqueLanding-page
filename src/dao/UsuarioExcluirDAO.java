/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conection.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author anton
 */
public class UsuarioExcluirDAO {
    
    Conexao conx = null;
    Connection conn = null;
    
    public void UsuarioExcluirDAO() {
        this.conx = new Conexao();
        this.conn = conx.getConection();
    }
    
    public void excluir(int id) {
        String sql = "delete from usuario where id = ?";
        
        try {
            PreparedStatement st = this.conn.prepareStatement(sql);
            
            st.setInt(1, id);
            
            st.executeQuery();
        } catch (Exception ex) {
             Logger.getLogger(UsuarioExcluirDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }
    
}
