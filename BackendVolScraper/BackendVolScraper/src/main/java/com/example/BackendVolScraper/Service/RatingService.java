package com.example.BackendVolScraper.Service;
import com.example.BackendVolScraper.Entity.Rating;
import com.example.BackendVolScraper.Entity.Users;
import com.example.BackendVolScraper.Repo.RatingRepo;
import com.example.BackendVolScraper.Repo.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class RatingService {
    @Autowired
    private RatingRepo ratingRepo;
    @Autowired
    private UsersRepo usersRepo;
    public void saveRating(Rating rating) {

        // Récupérer le dernier utilisateur ajouté
        Users lastUser = usersRepo.findTopByOrderByIdDesc();
        // Si un utilisateur a été trouvé, définir son nom dans l'attribut name du rating
        if (lastUser != null) {
            rating.setName(lastUser.getName());
            rating.setEmail(lastUser.getEmail());
        }
        ratingRepo.save(rating);

        updateAverageRating();
    }
    private void updateAverageRating() {
        List<Rating> ratings = ratingRepo.findAll();
        int totalStars = ratings.stream().mapToInt(Rating::getStars).sum();
        double average = (double) totalStars / ratings.size();
        ratings.forEach(rating -> rating.setAverageRating(average));
        ratingRepo.saveAll(ratings);
    }

    public Iterable<Rating> listAll() {
        return  this.ratingRepo.findAll();
    }
}
