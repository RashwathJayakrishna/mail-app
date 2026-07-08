package com.jktech.mailapp.service;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.jktech.mailapp.embeddable.RecipientRequest;
import com.jktech.mailapp.payload.MailRequest;
import com.jktech.mailapp.util.Utils;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MailService {

	
	 
	    private final JavaMailSender mailSender;
	     private final Utils utils;
	 

	 
			/*
			 * public void sendEmail() {
			 * 
			 * SimpleMailMessage message = new SimpleMailMessage();
			 * message.setTo("rashwathjk99@gmail.com"); message.setSubject("mail-app test");
			 * message.setText("hi");
			 * 
			 * mailSender.send(message);
			 * 
			 * }
			 */



	public Map<String, String> sendEmail(MailRequest request) throws IOException {

        Map<String, String> mailStatus = new LinkedHashMap<>();

        for (RecipientRequest recipient : request.getRecipients()) {

            try {
                MimeMessage message = mailSender.createMimeMessage();

                MimeMessageHelper helper = new MimeMessageHelper(message, true);

                helper.setTo(recipient.getEmail());
                helper.setSubject(request.getSubject());

                String body = request.getContent().replace("name-replace", recipient.getName());

                helper.setText(body, true);

                if (request.getFile() != null && !request.getFile().isEmpty()) {
                    helper.addAttachment(
                            request.getFile().getOriginalFilename(),
                            new ByteArrayResource(request.getFile().getBytes()));
                }

                mailSender.send(message);

                mailStatus.put(recipient.getEmail(), "SUCCESS");

            } catch (Exception ex) {

                mailStatus.put(recipient.getEmail(), "FAILED : " + ex.getMessage());
            }
        }

        return mailStatus;
    }

}
