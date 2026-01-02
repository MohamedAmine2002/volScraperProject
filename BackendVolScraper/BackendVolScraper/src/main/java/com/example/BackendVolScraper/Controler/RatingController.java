package com.example.BackendVolScraper.Controler;
import com.example.BackendVolScraper.Entity.Flights;
import com.example.BackendVolScraper.Entity.Rating;
import com.example.BackendVolScraper.Service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")

@RestController
public class RatingController {
    @Autowired
    private RatingService ratingService;

    @PostMapping("/api/ratings")
    public void saveRating(@RequestBody Rating rating) {
        ratingService.saveRating(rating);
    }
    @GetMapping(value= "/api/ratings/GetAll")
    private Iterable<Rating> getallRtings() {
        return ratingService.listAll();
    }
}
