package com.example.BackendVolScraper.Controler;
import com.example.BackendVolScraper.Entity.Flights;
import com.example.BackendVolScraper.Entity.Search;
import com.example.BackendVolScraper.Service.SearchService;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/searchs")
public class SearchControler {
    private SearchService searchService;
    @Autowired
    public SearchControler(SearchService searchService) {
        this.searchService = searchService;
    }
    @GetMapping("/GetAll")
    public List<Search> getAllFlights() {
        return searchService.getAllSearchs();
    }
    @GetMapping("/latest")
    public Search getLatestSearch() {
        return searchService.getLatestSearch();
    }
    @GetMapping(value= "/GetAlla")
    private Iterable<Search> getsearchs() {

        return searchService.listAll();
    }

}

