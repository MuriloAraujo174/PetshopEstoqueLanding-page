
package main;

import beans.Produto;
import dao.BuscarPorProdutos;
import dao.BuscarProdutoPorNameDAO;
import dao.CadastroDeProdutosDAO;
import dao.FonecedorCompletoDAO;
import dao.FornecedorDAO;
import dao.ListagemDeProdutosDAO;
import dao.ListagemUsuarioDAO;
import dao.UsuarioBuscarporIDDAO;
import dao.UsuarioCadastroDAO;
import dao.UsuarioCompletoDAO;
import dao.UsuarioExcluirDAO;
import java.util.ArrayList;
import java.util.List;

public class petshopEstoque3 {

    public static void main(String[] args) {
        
        BuscarPorProdutos produtos = new BuscarPorProdutos();
        
        System.out.println(produtos.lista());
        
        BuscarProdutoPorNameDAO produto2 = new BuscarProdutoPorNameDAO();
        
        System.out.println(produto2.buscarIDProdutoPorName("Sabonete Samicida"));
        
//        CadastroDeProdutosDAO cadastroProduto = new CadastroDeProdutosDAO();
//        
//        Produto produto3 = new Produto();
//        
//        produto3.setNome("Ração parque god");
//        produto3.setQuantidade(200);
//        produto3.setValor(30.00);
//       
//        cadastroProduto.cadastro(produto3);
        
        ListagemUsuarioDAO listaUsuario = new ListagemUsuarioDAO();
        
        System.out.println(listaUsuario.listar());
        
//        UsuarioCadastroDAO cadastroUsuario = new UsuarioCadastroDAO();
//        
//        UsuarioCompletoDAO usuario = new UsuarioCompletoDAO();
        
//        usuario.getUsuario().setNome("Selma");
//        usuario.getUsuario().setSobreNome("Oliveira");
//        usuario.getCpf().setCpf("096345077378");
//        usuario.getLogin().setEmail("Selma@gmail.com");
//        usuario.getLogin().setSenha("Senha12345");
//        usuario.getTyperuser().setTyperUSer("Usuario");
//        
//        cadastroUsuario.cadastra(usuario);
        
        UsuarioBuscarporIDDAO buscar = new UsuarioBuscarporIDDAO();
        
        System.out.println(buscar.buscarPorID(10));
        
//        UsuarioExcluirDAO excluirUser = new UsuarioExcluirDAO();
//        
//        excluirUser.excluir(10);

//        FonecedorCompletoDAO fornecedor = new FonecedorCompletoDAO();
//
//        FornecedorDAO fornecedorCadastro = new FornecedorDAO();
//        
//        fornecedor.getProduto().setId(8);
//        fornecedor.getFornecedor().setNome("Ração de ouro");
//        fornecedor.getEndereco().setPais("Brasil");
//        fornecedor.getEndereco().setEstado("São Paulo");
//        fornecedor.getEndereco().setBairo("Centro");
//        fornecedor.getEndereco().setRua("novoBairro");
//        fornecedor.getEndereco().setCep("1250000");
//        fornecedor.getCnpj().setCnpj("192836772634");
//        
//        
//        fornecedorCadastro.cadastroFornecedor(fornecedor);

        
          
    }
    
}
