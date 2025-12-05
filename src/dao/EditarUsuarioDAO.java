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
public class EditarUsuarioDAO {
    
    Conexao conx = null;
    Connection conn = null;
    
    
    EditarUsuarioDAO() {
        this.conx = new Conexao();
        this.conn = this.conx.getConection();
    }
    
    public void editar(UsuarioCompletoDAO dto) {
        String sql = "update usuario set nome = ?, sobrenome = ?, cpf = ?, email = ? where id = ?";
        
        try {
            PreparedStatement st = this.conn.prepareStatement(sql);
            
            st.setString(1, dto.getUsuario().getNome());
            st.setString(2, dto.getUsuario().getSobreNome());
            st.setString(3, dto.getCpf().getCpf());
            st.setString(4, dto.getLogin().getEmail());
            st.setInt(5, dto.getUsuario().getId());
            
            st.executeUpdate();
            
        } catch (Exception ex) {
             Logger.getLogger(EditarUsuarioDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
        
    }
    
}
