package dao;

import beans.Login;
import conection.Conexao;
import cription.Criptografia;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class UsuarioValidarUsuarioSeguroDAO {
    Conexao conx = null;
    Connection conn = null;
    
    public void UsuarioVCalidarUsuarioSeguroDAO() {
        this.conx = new Conexao();
        this.conn = conx.getConection();
    }
    
    public UsuarioCompletoDAO validarUsuarioSefuro(Login login) {
        String sql = "String sql = \"select * from usuario where email = ? and senha = ?\";";

        String loginEncontrado = null;
        
        try {
            PreparedStatement st = conn.prepareStatement(sql);
            
            st.setString(1, login.getEmail());
            st.setString(2, Criptografia.getSHA256(login.getSenha()));
            
            ResultSet rs = st.executeQuery();
            
            while(rs.next()) {
                UsuarioCompletoDAO dto = new UsuarioCompletoDAO();
                
                dto.getUsuario().setId(rs.getInt("id"));
                dto.getUsuario().setNome(rs.getString("nome"));
                dto.getUsuario().setSobreNome(rs.getString("sobrenome"));
                dto.getCpf().setCpf(rs.getString("cpf"));
                dto.getLogin().setEmail(rs.getString("email"));
                dto.getLogin().setSenha(rs.getString("senha"));
                dto.getTyperuser().setTyperUSer(rs.getString("tipoFuncionario"));
                
                return dto;
            }
            
        } catch (Exception ex) {
             JOptionPane.showMessageDialog(null, ex.getMessage());
        }
            
        return null;
    }
}
