/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.io.FileOutputStream;

// iText para PDF
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import conection.Conexao;

public class GeraPDFDAO {
    
    private Conexao conex;
    private Connection conn;
    
    public void GeraPDFDAO() {
        this.conex = new Conexao();
        this.conn = conex.getConection();
    }
    
     public String geraPDF() {
        String caminho = "C:\\Users\\anton\\Documents\\Relatorios\\relatorio.pdf";
        String sql = "SELECT * FROM produto";
        
        try {
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(caminho));
            document.open();

            document.add(new Paragraph("Relatório de Produtos"));
            document.add(new Paragraph(" "));

            // Criar tabela com 3 colunas
            PdfPTable tabela = new PdfPTable(3);
            tabela.addCell("Nome");
            tabela.addCell("Quantidade");
            tabela.addCell("Preço");

            PreparedStatement st = this.conn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                tabela.addCell(rs.getString("nome"));
                tabela.addCell(String.valueOf(rs.getInt("quant_ent")));
                tabela.addCell(String.valueOf(rs.getDouble("preco")));
            }

            document.add(tabela);
            document.close();

            rs.close();
            st.close();

            System.out.println("✅ PDF gerado em: " + caminho);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return caminho;
    }
}
