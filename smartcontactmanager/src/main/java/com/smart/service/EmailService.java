package com.smart.service;

import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.springframework.stereotype.Service;

@Service
public class EmailService {
	public boolean sendEmail(String subject, String message, String to) {

		boolean f = false;
		
//    	rest of the code 
		String from = "jayeshrepale2002@gmail.com";

//        variable for gmail 
		String host = "smtp.gmail.com";

		// get the system properties
		Properties properties = new Properties();

//        setting important information to properties object  
		
//		host set 
		properties.put("mail.smtp.host", host);
		properties.put("mail.smtp.port", "465");
		properties.put("mail.smtp.ssl.enable", "true");
		properties.put("mail.smtp.auth", "true");

		
//		Step 1: to get the session object 
		Session session = Session.getInstance(properties, new Authenticator() {
			@Override
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication("jayeshrepale2002@gmail.com", "Starlord12345"); // replace with your app
																								// password
			}
		});

		session.setDebug(true); // enables debug output
		
//		Step 2: compose the message [text, multi media] 
//				MimeMessage m = new MimeMessage(session);

		try {
			// Compose the message
			MimeMessage mimeMessage = new MimeMessage(session);
			mimeMessage.setFrom(new InternetAddress(from));
			mimeMessage.addRecipient(Message.RecipientType.TO, new InternetAddress(to));
			mimeMessage.setSubject(subject);
//			mimeMessage.setText(message);
			mimeMessage.setContent(message, "text/html");

			// Send the message
			Transport.send(mimeMessage);
			System.out.println("Email sent successfully...");
			
			f = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return f;
	}

}
