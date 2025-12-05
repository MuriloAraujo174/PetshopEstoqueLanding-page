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
    
    public void cadastroFornecedor(FonecedorCompletoDAO dto) {
        
        
        BuscarProdutoPorNameDAO buscar = new BuscarProdutoPorNameDAO();
        
        int idProduto = buscar.buscarIDProdutoPorName(dto.getProduto().getNome());
        
        try {
           PreparedStatement st = this.conn.prepareStatement(sql);
            
           st.setString(1, dto.getFornecedor().getNome());
           st.setString(2, dto.getEndereco().getPais());
           st.setString(3, dto.getEndereco().getEstado());
           st.setInt(4, dto.getProduto().getId());
           st.setString(5, dto.getEndereco().getRua());
           st.setString(6, dto.getEndereco().getBairo());
           st.setString(7, dto.getEndereco().getCep());
           st.setString(8, dto.getContato().getContato());
           st.setString(9, dto.getCnpj().getCnpj());
           
           st.executeUpdate();
            
            
        } catch (Exception ex) {
             Logger.getLogger(FornecedorDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }
            
            
}
