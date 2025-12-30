package utility;

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;


public class SendEmail {

    public static void main(String[] args) {
        
        
        String recipientEmail = "rajeevmahto@recindia.com";
        String ccEmail = "love.mishra@recindia.com";
        String subject = "This is Subject";
        String body = "This is a test mail";

        //sendEmail(recipientEmail, subject, body);
        sendEmailWithCC(recipientEmail, ccEmail, subject, body);
        
    }

    public static void sendEmail(String recipientEmail, String subject, String body) {
				    	String senderEmail = "donotreply@recindia.com";
				    	String senderPassword= "R#eC_L$2024";				    	
				        Properties props = new Properties();
				        props.put("mail.smtp.auth", "true");
				        props.put("mail.smtp.starttls.enable", "true");
				        props.put("mail.smtp.host", "smtp.office365.com"); 
				        props.put("mail.smtp.port", "587");				
				        
				        Session session = Session.getInstance(props, new Authenticator() {
				            protected PasswordAuthentication getPasswordAuthentication() {
				                return new PasswordAuthentication(senderEmail, senderPassword);
				            }
				        });
				
				        try {
				            
				            Message message = new MimeMessage(session);
				            message.setFrom(new InternetAddress(senderEmail));
				            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipientEmail));
				            message.setSubject(subject);
				            message.setText(body);
				
				            
				            Transport.send(message);
				            System.out.println("Mail successfully sent");
				
				        } catch (MessagingException e) {
				            e.printStackTrace();
				        }
    }
    
    
    public static void sendEmailWithCC(String recipientEmail, String ccEmail,
            String subject, String body) {
    	
    				String senderEmail = "donotreply@recindia.com";
    				String senderPassword= "R#eC_L$2024";
    		
					Properties props = new Properties();
					props.put("mail.smtp.auth", "true");
					props.put("mail.smtp.starttls.enable", "true");
					props.put("mail.smtp.host", "smtp.office365.com");
					props.put("mail.smtp.port", "587");
					
					Session session = Session.getInstance(props, new Authenticator() {
					protected PasswordAuthentication getPasswordAuthentication() {
					return new PasswordAuthentication(senderEmail, senderPassword);
					}
					});
					
					try {
					Message message = new MimeMessage(session);
					message.setFrom(new InternetAddress(senderEmail));
					message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipientEmail));
					
					
					if (ccEmail != null && !ccEmail.trim().isEmpty()) {
					message.setRecipients(Message.RecipientType.CC, InternetAddress.parse(ccEmail));
					}
					
					message.setSubject(subject);
					message.setText(body);
					
					Transport.send(message);
					System.out.println("Mail successfully sent");
					
					} catch (MessagingException e) {
					e.printStackTrace();
					}
    	}
    
}