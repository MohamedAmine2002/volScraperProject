package com.example.BackendVolScraper.Repo;
import com.example.BackendVolScraper.Entity.Users;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface UsersRepo extends MongoRepository<Users,String> {
    Users findTopByOrderByIdDesc();
}
