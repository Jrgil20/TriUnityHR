package test.java;

import org.junit.jupiter.api.Test;
import triunityhr.controller.Email;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class EmailTest {

    @Test
    public void testAuthenticateEmail() {
        // Arrange
        Email email = new Email();

        // Act
        Session session = email.authenticateEmail();

        // Assert
        assertNotNull(session);
    }

    @Test
    public void testSendEmail() {
        // Arrange
        Email email = new Email();
        String to = "fariasjr223@gmail.com";
        String subject = "Test Subject";
        String body = "Test Body";

        // Mock MimeMessage
        MimeMessage mimeMessage = mock(MimeMessage.class);
        doNothing().when(mimeMessage).setFrom(any());
        doNothing().when(mimeMessage).setRecipient(any(), any());
        doNothing().when(mimeMessage).setSubject(any());
        doNothing().when(mimeMessage).setText(any());

        // Mock Session
        Session session = mock(Session.class);
        when(session.getTransport(anyString())).thenReturn(mock(Transport.class));
        when(session.createMimeMessage()).thenReturn(mimeMessage);

        // Act
        email.sendEmail(to, subject, body);

        // Assert
        verify(session, times(1)).getTransport(anyString());
        verify(session, times(1)).createMimeMessage();
        verify(mimeMessage, times(1)).setFrom(any());
        verify(mimeMessage, times(1)).setRecipient(any(), any());
        verify(mimeMessage, times(1)).setSubject(any());
        verify(mimeMessage, times(1)).setText(any());
        verify(session.getTransport(anyString()), times(1)).send(mimeMessage);
    }

    @Test
    public void testSendEmail_ExceptionThrown() {
        // Arrange
        Email email = new Email();
        String to = "fariasjr223@gmail.com";
        String subject = "Test Subject";
        String body = "Test Body";

        // Mock MimeMessage
        MimeMessage mimeMessage = mock(MimeMessage.class);
        doNothing().when(mimeMessage).setFrom(any());
        doNothing().when(mimeMessage).setRecipient(any(), any());
        doNothing().when(mimeMessage).setSubject(any());
        doNothing().when(mimeMessage).setText(any());

        // Mock Session
        Session session = mock(Session.class);
        when(session.getTransport(anyString())).thenReturn(mock(Transport.class));
        when(session.createMimeMessage()).thenReturn(mimeMessage);

        // Mock Transport
        Transport transport = mock(Transport.class);
        doThrow(new MessagingException()).when(transport).send(mimeMessage);
        when(session.getTransport(anyString())).thenReturn(transport);

        // Act and Assert
        assertThrows(MessagingException.class, () -> email.sendEmail(to, subject, body));
    }
}