package com.example.BackendVolScraper.Service;

import com.example.BackendVolScraper.Entity.Flights;
import com.example.BackendVolScraper.Entity.Search;
import com.example.BackendVolScraper.Repo.SearchRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class SearchService {
    private  final SearchRepo searchRepo;
    @Autowired
    public SearchService(SearchRepo searchRepo) {
        this.searchRepo = searchRepo;
    }

        public List<Search> getAllSearchs() {
            return searchRepo.findAll();
        }
    public Search getLatestSearch() {
        return searchRepo.findTopByOrderByIdDesc();
    }
    public Iterable<Search> listAll() {

        return  this.searchRepo.findAll();
    }


    }