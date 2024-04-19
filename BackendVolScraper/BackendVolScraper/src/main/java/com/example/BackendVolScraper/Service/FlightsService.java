package com.example.BackendVolScraper.Service;

import com.example.BackendVolScraper.Entity.Flights;
import com.example.BackendVolScraper.Repo.FlightsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FlightsService {
    @Autowired
    private final FlightsRepo repo;

    public FlightsService(FlightsRepo repo) {

        this.repo = repo;
    }

    public Iterable<Flights> listAll() {

        return  this.repo.findAll();
    }
}
