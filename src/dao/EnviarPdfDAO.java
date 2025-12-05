package dao;

// JavaMail e anexos
import java.io.File;
import javax.mail.*;
import javax.mail.internet.*;
import javax.activation.*;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author anton
 */
public class EnviarPdfDAO {
    
    public void Enviar(File arquivo) {
        String remetente = "seuemail@gmail.com";
        String senha = "sua-senha-de-aplicativo"; // Gmail precisa de App Password
        String destinatario = "destinatario@gmail.com";

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new javax.mail.Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(remetente, senha);
            }
        });

        try {
            // Cria a mensagem
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(remetente));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
            message.setSubject("Relatório de Produtos");

            // Corpo do e-mail
            BodyPart texto = new MimeBodyPart();
            texto.setText("Segue em anexo o relatório de produtos.");

            // Anexo
            MimeBodyPart anexo = new MimeBodyPart();
            DataSource source = new FileDataSource(arquivo);
            anexo.setDataHandler(new DataHandler(source));
            anexo.setFileName("relatorio.pdf");

            // Junta corpo + anexo
            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(texto);
            multipart.addBodyPart(anexo);

            message.setContent(multipart);

            // Envia
            Transport.send(message);

            System.out.println("✅ Email enviado com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
