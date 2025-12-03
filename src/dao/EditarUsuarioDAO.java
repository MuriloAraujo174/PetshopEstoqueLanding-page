/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import beans.Usuario;
import conection.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;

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
    
    public void editar(Usuario usuario) {
        String sql = "update usuario set nome = ?, sobrenome = ?, cpf = ?, email = ? where id = ?";
        
        try {
            PreparedStatement st = this.conn.prepareStatement(sql);
        } catch (Exception e) {
        }
        
    }
    
}
