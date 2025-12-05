package dao;

import beans.CpfOuCnpj;
import beans.Login;
import beans.TyperUser;
import beans.Usuario;

public class UsuarioCompletoDAO {
    private Usuario usuario;
    private CpfOuCnpj cpf;
    private Login login;
    private TyperUser typeruser;

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public CpfOuCnpj getCpf() {
        return cpf;
    }

    public void setCpf(CpfOuCnpj cpf) {
        this.cpf = cpf;
    }

    public Login getLogin() {
        return login;
    }

    public void setLogin(Login login) {
        this.login = login;
    }

    public TyperUser getTyperuser() {
        return typeruser;
    }

    public void setTyperuser(TyperUser typeruser) {
        this.typeruser = typeruser;
    }
    
    
}
