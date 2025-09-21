package com.softpro.SAP.API;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;

@Service
public class SendAutoEmail {
	
	@Autowired
	private JavaMailSender mailSender;
	
	public void SendConfirmationEmail(String email, String password, String userid, String name) 
	{
		String subject = "Registration Approved - You can Login Now";
		String message = "<html> <body>"
				        +"<p>Dear "+name+",</p>"
				        +"<p>Congratulations your registration has been sucessfully aproved by admin.<br> you can now login using your credentials</p>"
				        +"<b> &nbsp; Login Here : </b> http://localhost:8181/alumnilogin <br>"
				        +"<b> &nbsp; Login Id(SPI ID) :</b> "+userid+"<br>"
				        +"<b> &nbsp; password :"+password+"<br></b>"
				        +"<p>if you need any help, feel free to contact us</p>"
				        +"<br><b>Regards,</b><br>"
				        +"Team Softpro India<br> 8423992384"
				
				        + "</body></html>";
		
		try {
			MimeMessage mimeMessage = mailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);
			helper.setTo(email);
			helper.setSubject(subject);
			helper.setText(message, true);  // enable html content
			mailSender.send(mimeMessage);
			
			
		} catch (Exception e) {
		 System.err.println("error"+e.getMessage());
			e.printStackTrace();
		}
		
		
	}

}
