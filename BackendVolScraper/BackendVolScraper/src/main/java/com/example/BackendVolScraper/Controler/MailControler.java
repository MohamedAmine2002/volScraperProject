package com.example.BackendVolScraper.Controler;

import com.example.BackendVolScraper.Entity.MailStructure;
import com.example.BackendVolScraper.Service.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mail")
public class MailControler {
    @Autowired
    private MailService mailService;
    @PostMapping("/send/{mail}")
    public String sendMail(@PathVariable String mail ,@RequestBody MailStructure mailStructure) {
    mailService.sendMail(mail,mailStructure);
    return "succefuly send mail";
    }


}
