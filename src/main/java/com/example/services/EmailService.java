package com.example.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.example.entities.User;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {
	
	@Autowired
	private JavaMailSender javaMailSender;
	
	@Value("${spring.mail.username}")
	private String sender;
	@Value("${spring.mail.webURI}")
	private String webURI;
	@Value("${spring.mail.createAccessURI}")
	private String createAccessURI;
	
	public void sendUserRegisterEmail(User user) {
		
		MimeMessage message = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, "UTF-8");
        try {
			helper.setFrom(sender);
			 helper.setTo(user.getEmail());
		        helper.setSubject("User Registration");
		        StringBuilder htmlMsg = new StringBuilder("<html><body>");
		        htmlMsg.append("<h2>Dear, ").append(user.getEmail()).append("</h2>");
		        htmlMsg.append("<p>Congratulations on registering yourself successfully with us !!").append(".</p>");
		        htmlMsg.append("<p>As a final step, please create your account password by following the link below:</p>");
		        String createAccess = String.format(createAccessURI, user.getEmail());
		        htmlMsg.append("<a href=\"").append(webURI).append(createAccess).append("\">")
		                .append(webURI).append(createAccess)
		                .append("</a>");

		        htmlMsg.append("<p>Best Wishes, <br/>").append(sender).append("</p>");
		        htmlMsg.append("</body></html>");
		        helper.setText(htmlMsg.toString(), true);
		        javaMailSender.send(message);
		} catch (MessagingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
       
		
		
	}

}
