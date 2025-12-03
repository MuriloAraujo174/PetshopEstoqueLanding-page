/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import beans.CpfOuCnpj;
import beans.Login;
import beans.TyperUser;
import beans.Usuario;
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
    
    public void UsuarioCadastroDAO() {
        this.conx = new Conexao();
        this.conn = this.conx.getConection();
    }
    
    public void cadastra(Usuario usuario) {

        CpfOuCnpj cpf = new CpfOuCnpj();
        Login login = new Login();
        Criptografia criptor = new Criptografia();
        TyperUser typerUser = new TyperUser();
        
        try {
            PreparedStatement st = this.conn.prepareStatement(sql);
            
            st.setString(1, usuario.getNome());
            st.setString(2, usuario.getSobreNome());
            st.setString(3, cpf.getCpf());
            st.setString(4, login.getEmail());
            st.setString(5, criptor.getSHA256(login.getSenha()));
            st.setString(6, typerUser.getTyperUSer());
            
            
        } catch (Exception e) {
        }
        
    }
}
