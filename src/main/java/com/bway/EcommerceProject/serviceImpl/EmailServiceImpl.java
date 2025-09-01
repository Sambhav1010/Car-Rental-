package com.bway.EcommerceProject.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.bway.EcommerceProject.model.Userdetails;
import com.bway.EcommerceProject.service.EmailService;
		

	
@Service
public class EmailServiceImpl implements EmailService{

	@Autowired
	private JavaMailSender mailsender;
	
	
	

	@Override
	public void getEmail(String email) {
		String subject="car booked confirm";
		String body="Dear Customer,\n\nYour Car has been successfully booked.\n" +
                "please leave your cheque and identity card with us before taking car \n\nThank you for choosing us.";
		
		
		SimpleMailMessage message=new SimpleMailMessage();
		
		message.setTo(email);
		message.setSubject(subject);
		message.setText(body);
		message.setFrom("sambhav.khanal4@gmail.com");
		
		mailsender.send(message);
		
	}




	@Override
	public void sendEmailConfirmation() {
		// TODO Auto-generated method stub
		
	}


}
