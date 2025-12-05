package dao;

import beans.CpfOuCnpj;
import beans.Login;
import beans.TyperUser;
import beans.Usuario;
import conection.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class UsuarioBuscarporIDDAO {
    Conexao conx = null;
    Connection conn = null;
    
    public void UsuarioBuscarporIDDAO() {
        this.conx = new Conexao();
        this.conn = conx.getConection();
    }
    
    public UsuarioCompletoDAO buscarPorID(int id) {
        String sql = "select * from usuario where id = ?";
        
        UsuarioCompletoDAO dto = new UsuarioCompletoDAO();
        
        try {
            PreparedStatement st = this.conn.prepareStatement(sql);
            
            st.setInt(1, id);
            
            ResultSet rs = st.executeQuery();
            
            if(rs.next()) {
                dto.getUsuario().setId(rs.getInt("id"));
                dto.getUsuario().setNome(rs.getString("nome"));
                dto.getUsuario().setSobreNome(rs.getString("sobrenome"));
                dto.getCpf().setCpf(rs.getString("cpf"));
                dto.getLogin().setEmail(rs.getString("email"));
                dto.getTyperuser().setTyperUSer(rs.getString("tipoFuncionario"));
                
            }
            
        } catch (Exception ex) {
            Logger.getLogger(UsuarioBuscarporIDDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
        
        return dto;
        
    }
    
}
