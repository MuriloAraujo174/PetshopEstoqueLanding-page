package dao;

import beans.Contato;
import beans.CpfOuCnpj;
import beans.Endereco;
import beans.Fornecedor;
import beans.Produto;
import conection.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class FornecedorDAO {
    private Conexao conex;
    private Connection conn;
    
    private String sql = "insert into fornecedor (nome, pais, estado, nomeProduto, rua, bairro, cep, contato, cnpj) value (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    public FornecedorDAO(){
        this.conex = new Conexao();
        this.conn = this.conex.getConection();
    }
    
    public void cadastroFornecedor(Fornecedor fornecedor) {
        
        Endereco endereco = new Endereco();
        Produto produto = new Produto();
        Contato contato = new Contato();
        CpfOuCnpj cpf = new CpfOuCnpj();
        BuscarProdutoPorNameDAO buscar = new BuscarProdutoPorNameDAO();
        
        int idProduto = buscar.buscarIDProdutoPorName(produto.getNome());
        
        try {
           PreparedStatement st = this.conn.prepareStatement(sql);
            
           st.setString(1, fornecedor.getNome());
           st.setString(2, endereco.getPais());
           st.setString(3, endereco.getEstado());
           st.setInt(4, idProduto);
           st.setString(5, endereco.getRua());
           st.setString(6, endereco.getBairo());
           st.setString(7, endereco.getCep());
           st.setString(8, contato.getContato());
           st.setString(9, cpf.getCpf());
           
           st.executeQuery();
            
            
        } catch (Exception ex) {
             Logger.getLogger(FornecedorDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }
            
            
}
