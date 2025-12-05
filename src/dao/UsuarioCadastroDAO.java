package dao;


import conection.Conexao;
import cription.Criptografia;
import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author anton
 */
public class UsuarioCadastroDAO {
    Conexao conx = null;
    Connection conn = null;
    
    String sql = "insert into usuario (nome, sobrenome, cpf, email, senha, tipoFuncionario) values (?, ?, ?, ?, ?, ?)";
    
    public UsuarioCadastroDAO() {
        this.conx = new Conexao();
        this.conn = this.conx.getConection();
    }
    
    public void cadastra(UsuarioCompletoDAO dto) {

        Criptografia criptor = new Criptografia();
        
        try {
            PreparedStatement st = this.conn.prepareStatement(sql);
            
            st.setString(1, dto.getUsuario().getNome());
            st.setString(2, dto.getUsuario().getSobreNome());
            st.setString(3, dto.getCpf().getCpf());
            st.setString(4, dto.getLogin().getEmail());
            st.setString(5, criptor.getSHA256(dto.getLogin().getSenha()));
            st.setString(6, dto.getTyperuser().getTyperUSer());
            
            st.executeUpdate();
            
        } catch (Exception e) {
        }
        
    }
}
