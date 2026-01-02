package com.example.BackendVolScraper.Service;
import com.example.BackendVolScraper.Entity.Search;
import com.example.BackendVolScraper.Entity.Users;
import com.example.BackendVolScraper.Repo.UsersRepo;
import com.example.BackendVolScraper.Repo.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UsersService {
    private final UsersRepo usersRepo;
    @Autowired
    public UsersService(UsersRepo usersRepo) {
        this.usersRepo = usersRepo;
    }
    public List<Users> GetAllUsers() {
        return usersRepo.findAll();
    }





}
