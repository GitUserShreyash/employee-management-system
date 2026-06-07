package com.shreyash.demo.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.shreyash.demo.model.Email;
import com.shreyash.demo.repo.EmailRepository;

@Service
public class EmailServiceImpl implements IEmailService {

	@Autowired
	private EmailRepository emailRepo;
	
	@Autowired
	private JavaMailSender mailSender;

	@Override
	public void sendEmail(String to, String subject, String body) {
		Email e = new Email();
		e.setRecipient(to);
		e.setSubject(subject);
		e.setMessage(body);
		e.setSentAt(LocalDateTime.now());
		try {
			
			SimpleMailMessage msg = new SimpleMailMessage();
			msg.setTo(to);
			msg.setSubject(subject);
			msg.setText(body);
			
			mailSender.send(msg);
			e.setStatus("Success");
			System.out.println("email sent successfully...");
			
		} catch (Exception ex) {
			e.setStatus("Failure");
			System.out.println("email could not be sent...");
			System.out.println(ex.getMessage());
		}
		
		emailRepo.save(e);
		System.out.println("email is saved to repo...");
	}

	@Override
	public void sendResetLink(String toEmail, String resetLink) {
		String subject ="Reset Your Password";
		String body = "Hello " + toEmail + ",\n\n"
		        + "We received a request to reset your password for your account.\n\n"
		        + "Click the link below to create a new password:\n"
		        + resetLink + "\n\n"
		        + "This link will expire in 15 minutes for security reasons.\n\n"
		        + "If you did not request a password reset, please ignore this email. "
		        + "Your account will remain secure.\n\n"
		        + "Regards,\n"
		        + "Employee Management System Support Team";
		
		sendEmail(toEmail, subject, body);
	}
	
}
