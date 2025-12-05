package dao;

import beans.Usuario;
import conection.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class ListagemUsuarioDAO {
    Conexao conx = null;
    Connection conn = null;
    
    public void ListagemUsuarioDAO() {
        this.conx = new Conexao();
        this.conn = this.conx.getConection();
    }
    
    public List<UsuarioCompletoDAO> listar() {
        String sql = "select * from usuario";
        
        UsuarioCompletoDAO dto = new UsuarioCompletoDAO();
        
        
        try {
            PreparedStatement st = this.conn.prepareStatement(sql);
            
            ResultSet rs = st.executeQuery();
            
            List<UsuarioCompletoDAO> lista = new ArrayList<>();
            
            while(rs.next()) {
                Usuario usuario = new Usuario();
                
                dto.getUsuario().setId(rs.getInt("id"));
                dto.getUsuario().setNome(rs.getString("nome"));
                dto.getUsuario().setSobreNome(rs.getString("sobrenome"));
                dto.getCpf().setCpf(rs.getString("cpf"));
                dto.getLogin().setEmail(rs.getString("email"));
                dto.getTyperuser().setTyperUSer(rs.getString("tipoFuncionario"));
                
                
                
                lista.add(dto);
                
            }
            
            return lista;
            
        } catch (Exception ex) {
             Logger.getLogger(ListagemUsuarioDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex.getMessage());
            return null;
        }
        
    }
    
    public List<UsuarioCompletoDAO> listar2() {
        String sql = "Select * from usuario";
        
        UsuarioCompletoDAO dto = new UsuarioCompletoDAO();
        
        try {
            PreparedStatement st = this.conn.prepareStatement(sql);
            
            ResultSet rs = st.executeQuery();
            
            List<UsuarioCompletoDAO> lista = new ArrayList<>();
            
            while(rs.next()) {
                Usuario usuario = new Usuario();
                
                dto.getUsuario().setId(rs.getInt("id"));
                dto.getUsuario().setNome(rs.getString("nome"));
                dto.getUsuario().setSobreNome(rs.getString("sobrenome"));
                dto.getCpf().setCpf(rs.getString("cpf"));
                dto.getLogin().setEmail(rs.getString("email"));
                dto.getTyperuser().setTyperUSer(rs.getString("tipoFuncionario"));
                
                lista.add(dto);
            }
            
            return lista;
            
            
        } catch (Exception ex) {
            Logger.getLogger(ListagemUsuarioDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex.getMessage());
            return null;
        }
    }
    
    
    
}
