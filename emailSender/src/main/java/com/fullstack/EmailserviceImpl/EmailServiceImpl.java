package com.fullstack.EmailserviceImpl;

import com.fullstack.entity.Email;
import com.fullstack.service.EmailService;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender javaMailSender;

    @Override
    public void sendMail(Email em) {

        try{

            MimeMessage message =javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message);

            helper.setFrom("pureveshbakhade2378@gmail.com");
            helper.setTo(em.getTo());
            helper.setSubject(em.getSubject());
            helper.setText(em.getMessage());

            javaMailSender.send(message);

        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
