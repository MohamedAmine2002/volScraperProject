package com.example.BackendVolScraper.Repo;
import com.example.BackendVolScraper.Entity.Flights;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FlightsRepo extends MongoRepository<Flights,String> {
}
