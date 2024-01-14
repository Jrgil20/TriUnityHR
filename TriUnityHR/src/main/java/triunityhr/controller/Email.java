package triunityhr.controller;

import java.util.Properties;

import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.AddressException;


public class Email {

     public static Session authenticateEmail() {
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.office365.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        return Session.getInstance(props, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication("TriunityHR@outlook.com", "AdminTriUnity");
                //se debe activar el acceso de aplicaciones poco seguras en la cuenta de correo
            }
        });
    }

    public static void sendEmail(String to, String subject, String body) {
        try {
            // Importar las clases necesarias
            Class.forName("javax.mail.Session");
            Class.forName("javax.mail.internet.MimeMessage");

            // Crear la sesión
            Session session = authenticateEmail();

            // Crear un mensaje de correo
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress("TriunityHR@outlook.com"));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(to));
            message.setSubject(subject);

            // Agregar el cuerpo del mensaje
            message.setText(body);

            // Enviar el mensaje
            Transport.send(message);

         } catch (AddressException e) {
        e.printStackTrace();
    } catch (MessagingException e) {
        e.printStackTrace();
    }
}
}