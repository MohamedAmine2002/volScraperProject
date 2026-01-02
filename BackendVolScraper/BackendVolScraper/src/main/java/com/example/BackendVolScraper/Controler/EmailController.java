package com.example.BackendVolScraper.Controler;
import com.example.BackendVolScraper.Entity.Users;
import com.example.BackendVolScraper.Repo.UsersRepo;
import com.example.BackendVolScraper.Service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;

import org.springframework.stereotype.Controller;

import java.util.List;


import java.util.List;
@Controller
public class EmailController {
    @Autowired
    private EmailService emailService;

    @Autowired
    private UsersRepo userRepository; // Repository pour accéder aux données des utilisateurs

   // @Scheduled(fixedDelay = 6000) // Cette annotation permet de planifier l'exécution de la méthode à une heure spécifique (ici, chaque jour à minuit)
    public void sendScheduledEmails() {
        System.out.println("Début de l'envoi des e-mails planifiés...");
        List<Users> users = userRepository.findAll(); // Récupère tous les utilisateurs de la base de données
        String subject = "Sujetaaaaa de l'e-mail";
        String text = "Contenu de l'e-mail";

        for (Users user : users) {
            emailService.sendEmail(user.getEmail(), subject, text); // Envoie un e-mail à chaque utilisateur
        }
        System.out.println("Début de l'envoi des e-mails planifiés...");
    }
}

