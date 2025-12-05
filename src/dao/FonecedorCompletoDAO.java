package dao;

import beans.Contato;
import beans.CpfOuCnpj;
import beans.Endereco;
import beans.Fornecedor;
import beans.Produto;

public class FonecedorCompletoDAO {
    private Endereco endereco;
    private CpfOuCnpj cnpj;
    private Contato contato;
    private Produto produto;
    private Fornecedor fornecedor;

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public CpfOuCnpj getCnpj() {
        return cnpj;
    }

    public void setCnpj(CpfOuCnpj cnpj) {
        this.cnpj = cnpj;
    }

    public Contato getContato() {
        return contato;
    }

    public void setContato(Contato contato) {
        this.contato = contato;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public Fornecedor getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(Fornecedor fornecedor) {
        this.fornecedor = fornecedor;
    }
}
