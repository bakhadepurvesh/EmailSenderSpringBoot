package com.fullstack.controller;


import com.fullstack.entity.Email;
import com.fullstack.service.EmailService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
public class EmailController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/")
    public String index(){
        return "index";
    }

    @PostMapping("/sendMail")
    public String sendMail(@ModelAttribute Email email) {

        emailService.sendMail(email);

        return "redirect:/";
    }

}
