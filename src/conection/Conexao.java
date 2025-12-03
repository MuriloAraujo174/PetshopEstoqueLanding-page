/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conection;


import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
/**
 *
 * @author anton
 */
public class Conexao {
    private String url = "jdbc:mysql://localhost/petshopestoque";
    private String root = "root";
    private String password = "113322";
    
    Connection conn = null;
    
    public Connection getConection() {
        try {
            
            if(conn == null || conn.isClosed()) {
                conn = DriverManager.getConnection(url, root, password);
                System.out.println("Conection bem sucedida");
                return conn;
            } else {
                return null;
            }
        } catch (Exception ex) {
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex.getMessage());
            return null;
        }
    }
    
    // Metodos de desconectar do banco de dados
    public void desconectar() throws SQLException{
        conn.close();
    }
    
}
