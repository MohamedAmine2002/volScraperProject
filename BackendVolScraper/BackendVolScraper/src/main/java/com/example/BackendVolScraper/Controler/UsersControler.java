package com.example.BackendVolScraper.Controler;


import com.example.BackendVolScraper.Entity.Users;
import com.example.BackendVolScraper.Service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/users")
public class UsersControler {
    private final UsersService usersService;
    @Autowired
    public UsersControler(UsersService usersService) {
        this.usersService = usersService;
    }
    @GetMapping("/GetAll")
    public List<Users> GetAllUsers() {
        return usersService.GetAllUsers();
    }
}
